package com.deathfrog.greenhousegardener.core.network;

import com.deathfrog.greenhousegardener.GreenhouseGardenerMod;
import com.deathfrog.greenhousegardener.core.colony.buildings.modules.RanchHerdListModule;
import com.minecolonies.api.colony.IColonyManager;
import com.minecolonies.api.colony.buildings.IBuilding;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;

/**
 * Updates one Ranch's butchering preference for an exact animal type.
 *
 * @param buildingPos Ranch building position receiving the update
 * @param entityType exact entity type identifier being configured
 * @param enabled whether the Rancher may butcher this type
 */
public record SetRanchHerdButcheringMessage(BlockPos buildingPos, ResourceLocation entityType, boolean enabled)
    implements IServerboundPayload
{
    @SuppressWarnings("null")
    public static final Type<SetRanchHerdButcheringMessage> ID =
        new Type<>(ResourceLocation.fromNamespaceAndPath(GreenhouseGardenerMod.MODID, "set_ranch_herd_butchering"));

    @SuppressWarnings("null")
    public static final StreamCodec<RegistryFriendlyByteBuf, SetRanchHerdButcheringMessage> STREAM_CODEC = StreamCodec.composite(
        BlockPos.STREAM_CODEC,
        SetRanchHerdButcheringMessage::buildingPos,
        ResourceLocation.STREAM_CODEC,
        SetRanchHerdButcheringMessage::entityType,
        ByteBufCodecs.BOOL,
        SetRanchHerdButcheringMessage::enabled,
        SetRanchHerdButcheringMessage::new);

    /**
     * Returns this payload's network type.
     *
     * @return payload type
     */
    @Override
    public Type<SetRanchHerdButcheringMessage> type()
    {
        return ID;
    }

    /**
     * Schedules the Ranch preference update on the server thread.
     *
     * @param context network payload context
     */
    public void onExecute(@NotNull final IPayloadContext context)
    {
        final Player player = context.player();
        context.enqueueWork(() -> execute(player));
    }

    /**
     * Applies the requested preference to the target Ranch module.
     *
     * @param player player who sent the payload
     */
    private void execute(final Player player)
    {
        if (player == null)
        {
            return;
        }

        final IBuilding building = IColonyManager.getInstance().getBuilding(player.level(), buildingPos);
        if (building == null)
        {
            return;
        }

        final RanchHerdListModule module = building.getModule(RanchHerdListModule.class, candidate -> true);
        if (module != null)
        {
            module.setButcheringEnabled(entityType, enabled);
        }
    }
}
