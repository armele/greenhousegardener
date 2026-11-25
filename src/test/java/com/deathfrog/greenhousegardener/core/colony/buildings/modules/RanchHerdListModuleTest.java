package com.deathfrog.greenhousegardener.core.colony.buildings.modules;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.Test;

import java.util.List;

import javax.annotation.Nonnull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RanchHerdListModuleTest
{
    private static final ResourceLocation DEER = id("deer");
    private static final ResourceLocation BOAR = id("boar");
    private static final ResourceLocation BEAR = id("bear");

    @Test
    void retainsFirstSeenOrderAcrossRescans()
    {
        assertEquals(
            List.of(DEER, BOAR, BEAR),
            RanchHerdOrder.reconcile(
                List.of(DEER, BOAR, BEAR),
                List.of(BEAR, DEER, BOAR)));
    }

    @Test
    void absentTypeRelinquishesItsPositionAndWaitingTypePromotes()
    {
        assertEquals(
            List.of(DEER, BEAR),
            RanchHerdOrder.reconcile(
                List.of(DEER, BOAR, BEAR),
                List.of(DEER, BEAR)));
    }

    @Test
    void returningTypeJoinsTheEndOfTheOrder()
    {
        assertEquals(
            List.of(DEER, BEAR, BOAR),
            RanchHerdOrder.reconcile(
                List.of(DEER, BEAR),
                List.of(BOAR, BEAR, DEER)));
    }

    @Test
    void initialDiscoveryUsesStableRegistryOrder()
    {
        assertEquals(
            List.of(BEAR, BOAR, DEER),
            RanchHerdOrder.reconcile(List.of(), List.of(DEER, BOAR, BEAR)));
    }

    @Test
    void butcheringDefaultsToEnabledAndCanBeOverridden()
    {
        final RanchHerdListModule module = new RanchHerdListModule();

        assertTrue(module.isButcheringEnabled(DEER));
        module.setButcheringEnabled(DEER, false);
        assertFalse(module.isButcheringEnabled(DEER));
        assertTrue(module.isButcheringEnabled(BOAR));
        module.setButcheringEnabled(DEER, true);
        assertTrue(module.isButcheringEnabled(DEER));
    }

    @Test
    void butcheringOverridePersistsAcrossSerialization()
    {
        final RanchHerdListModule saved = new RanchHerdListModule();
        saved.setButcheringEnabled(DEER, false);
        final CompoundTag tag = new CompoundTag();
        saved.serializeNBT(null, tag);

        final RanchHerdListModule loaded = new RanchHerdListModule();
        loaded.deserializeNBT(null, tag);

        assertFalse(loaded.isButcheringEnabled(DEER));
        assertTrue(loaded.isButcheringEnabled(BOAR));
    }

    private static ResourceLocation id(final @Nonnull String path)
    {
        return ResourceLocation.fromNamespaceAndPath("test", path);
    }
}
