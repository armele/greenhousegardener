package com.deathfrog.greenhousegardener.core.blocks;

import com.deathfrog.greenhousegardener.GreenhouseGardenerMod;
import com.minecolonies.api.items.ModTags;
import com.minecolonies.core.blocks.MinecoloniesCropBlock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class BlockBlackBean extends MinecoloniesCropBlock
{
    public static final String BLOCK_NAME = "black_bean";

    /**
     * Creates a black bean crop for MineColonies farmland in cold biomes.
     */
    public BlockBlackBean()
    {
        super(BLOCK_NAME, com.minecolonies.api.blocks.ModBlocks.farmland, List.of(Blocks.SHORT_GRASS, Blocks.TALL_GRASS, Blocks.FERN), ModTags.coldBiomes);
    }

    /**
     * Returns the registry identifier for the planted crop block.
     *
     * @return the black bean block identifier
     */
    @Override
    public ResourceLocation getRegistryName()
    {
        return ResourceLocation.fromNamespaceAndPath(GreenhouseGardenerMod.MODID, BLOCK_NAME);
    }
}
