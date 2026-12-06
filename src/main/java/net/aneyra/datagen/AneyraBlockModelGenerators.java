package net.aneyra.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;

public final class AneyraBlockModelGenerators {

    private AneyraBlockModelGenerators() {}

    static {
        BlockModelGenerators.TEXTURED_MODELS =
                new HashMap<>(BlockModelGenerators.TEXTURED_MODELS);

        BlockModelGenerators.FULL_BLOCK_MODEL_CUSTOM_GENERATORS =
                new HashMap<>(
                        BlockModelGenerators.FULL_BLOCK_MODEL_CUSTOM_GENERATORS
                );
    }

    public static void registerTexturedModel(
            Block block,
            TexturedModel.Provider provider
    ) {
        BlockModelGenerators.TEXTURED_MODELS.put(
                block, provider.get(block)
        );
    }

    public static void registerBlockStateGenerator(
            Block block,
            AneyraBlockStateGenerator generator
    ) {
        BlockModelGenerators.FULL_BLOCK_MODEL_CUSTOM_GENERATORS.put(
                block, generator::create
        );
    }
}