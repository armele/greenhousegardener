package com.deathfrog.greenhousegardener.core.event;

import com.deathfrog.greenhousegardener.ModResearch;
import com.deathfrog.greenhousegardener.core.ModTags;
import com.deathfrog.greenhousegardener.core.colony.buildings.jobs.JobRancher;
import com.deathfrog.greenhousegardener.core.colony.buildings.modules.BuildingModules;
import com.deathfrog.greenhousegardener.core.entity.EntityAIWorkRancher;
import com.minecolonies.api.colony.buildings.IBuilding;
import com.minecolonies.api.entity.citizen.AbstractEntityCitizen;
import com.minecolonies.api.util.StatsUtil;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/**
 * Applies the Rancher's job-specific resistance to animal attacks.
 */
public final class RancherDamageHandler
{
    private static final String RANCH_ATTACKED_BY = "ranch_attacked_by";

    private static final double INDIRECT_ATTACKER_SEARCH_RANGE = 0.25D;
    private static final double BASE_MITIGATION = 0.20D;
    private static final double MAX_MITIGATION = 0.80D;
    private static final double BASE_BUTCHERING_DAMAGE = 6.0D;

    private RancherDamageHandler()
    {
    }

    /**
     * Records animal attacks against Ranchers, applies skill- and
     * research-based mitigation, and disengages dangerous encounters when the
     * mitigated hit would leave the Rancher below the safety threshold.
     *
     * @param event incoming living-entity damage event
     */
    public static void onIncomingDamage(final LivingIncomingDamageEvent event)
    {
        if (!(event.getEntity() instanceof AbstractEntityCitizen citizen)
            || !(citizen.getCitizenJobHandler().getColonyJob() instanceof JobRancher job))
        {
            return;
        }

        final Animal attacker = getAnimalAttacker(citizen, event.getSource());
        if (attacker == null)
        {
            return;
        }

        final IBuilding workBuilding = job.getCitizen().getWorkBuilding();
        if (workBuilding == null)
        {
            return;
        }

        StatsUtil.trackStatByName(
            workBuilding, RANCH_ATTACKED_BY, attacker.getType().getDescriptionId(), 1);

        if (RancherEncounterSafety.isDamageSuppressed(citizen, attacker))
        {
            event.setAmount(0.0F);
            RancherEncounterSafety.reinforcePacification(citizen, attacker);
            final EntityAIWorkRancher workerAI = job.getWorkerAI();
            if (workerAI != null)
            {
                workerAI.disengageFromAnimal(attacker);
            }
            return;
        }

        final int primarySkill = job.getCitizen().getCitizenSkillHandler()
            .getLevel(workBuilding.getModule(BuildingModules.RANCHER_WORK).getPrimarySkill());
        final double researchMitigation = job.getCitizen().getColony().getResearchManager()
            .getResearchEffects().getEffectStrength(ModResearch.RESEARCH_RANCHER_ANIMAL_RESISTANCE);
        final double mitigation = calculateMitigation(primarySkill, researchMitigation);
        final float mitigatedDamage = (float) (event.getAmount() * (1.0D - mitigation));

        event.setAmount(mitigatedDamage);
        if (citizen.getHealth() - mitigatedDamage
            < citizen.getMaxHealth() * RancherEncounterSafety.DISENGAGE_HEALTH_RATIO)
        {
            RancherEncounterSafety.disengage(citizen, attacker);
            citizen.callForHelp(attacker, 16);
            final EntityAIWorkRancher workerAI = job.getWorkerAI();
            if (workerAI != null)
            {
                workerAI.disengageFromAnimal(attacker);
            }
        }
    }

    /**
     * Calculates animal-attack mitigation from the Rancher's primary skill and
     * colony research, subject to the overall mitigation cap.
     *
     * @param primarySkill Rancher's primary skill level
     * @param researchMitigation additive mitigation supplied by research
     * @return mitigated fraction in the range from zero through the configured
     *         cap
     */
    static double calculateMitigation(final int primarySkill, final double researchMitigation)
    {
        final double skillMultiplier = 1.0D + Math.max(0, primarySkill) / 100.0D;
        return Math.min(
            MAX_MITIGATION,
            (BASE_MITIGATION + Math.max(0.0D, researchMitigation)) * skillMultiplier);
    }

    /**
     * Calculates the Rancher's butcher-swing damage from the base damage and
     * primary skill multiplier.
     *
     * @param primarySkill Rancher's primary skill level
     * @return damage dealt by a butcher swing
     */
    public static double calculateButcheringDamage(final int primarySkill)
    {
        return BASE_BUTCHERING_DAMAGE * (1.0D + Math.max(0, primarySkill) / 100.0D);
    }

    /**
     * Resolves the animal responsible for a damage event.
     *
     * Entityless cactus damage is attributed to a nearby animal whose type is
     * explicitly tagged as an indirect damage dealer. The narrowly gated
     * spatial lookup covers contact damage without searching for ordinary
     * damage events or other worker jobs.
     *
     * @param victim Rancher receiving the damage
     * @param source incoming damage source
     * @return direct or owning animal attacker, or {@code null}
     */
    @SuppressWarnings("null")
    private static Animal getAnimalAttacker(
        final AbstractEntityCitizen victim,
        final DamageSource source)
    {
        final Entity direct = source.getDirectEntity();
        if (direct instanceof Animal animal)
        {
            return animal;
        }
        if (source.getEntity() instanceof Animal animal)
        {
            return animal;
        }
        if (!source.is(DamageTypes.CACTUS))
        {
            return null;
        }

        Animal nearestAttacker = null;
        double nearestDistance = Double.MAX_VALUE;
        
        for (final Animal animal : victim.level().getEntitiesOfClass(
            Animal.class,
            victim.getBoundingBox().inflate(INDIRECT_ATTACKER_SEARCH_RANGE),
            candidate -> candidate.getType().is(ModTags.ENTITY_TYPES.RANCH_INDIRECT_DAMAGE)))
        {
            final double distance = victim.distanceToSqr(animal);
            if (distance < nearestDistance)
            {
                nearestAttacker = animal;
                nearestDistance = distance;
            }
        }
        return nearestAttacker;
    }
}
