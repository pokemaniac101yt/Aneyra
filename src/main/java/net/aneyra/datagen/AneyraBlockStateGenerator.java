package net.aneyra.datagen;

import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.model.ModelInstance;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;

@FunctionalInterface
public interface AneyraBlockStateGenerator {

    BlockModelDefinitionGenerator create(
            Block block,
            Variant normal,
            TextureMapping mapping,
            BiConsumer<Identifier, ModelInstance> modelOutput
    );
}