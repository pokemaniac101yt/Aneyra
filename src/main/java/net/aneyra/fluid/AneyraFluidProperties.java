package net.aneyra.fluid;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;

public class AneyraFluidProperties {

    private AneyraFluidProperties() {
    }

    public static class WaterProperties {
        private Supplier<Item> bucket = () -> Items.WATER_BUCKET;
        private Supplier<Block> block = () -> Blocks.WATER;
        private float heightFactor = 9.0f;
        private int ambientSoundFrequency = 64;
        private SoundEvent ambientSoundEvent = SoundEvents.WATER_AMBIENT;
        private SoundSource ambientSoundSource = SoundSource.AMBIENT;
        private int slopeFindDistance = 4;
        private int dropOff = 1;
        private int tickDelay = 5;


        private WaterProperties() {
        }

        public static WaterProperties of() { return new WaterProperties(); }

        public WaterProperties bucket(Supplier<Item> bucket) {
            this.bucket = bucket;
            return this;
        }

        public WaterProperties block(Supplier<Block> block) {
            this.block = block;
            return this;
        }

        public WaterProperties heightFactor(float heightFactor) {
            this.heightFactor = heightFactor;
            return this;
        }

        public WaterProperties ambientSoundFrequency(int ambientSoundFrequency) {
            this.ambientSoundFrequency = ambientSoundFrequency;
            return this;
        }

        public WaterProperties ambientSoundEvent(SoundEvent ambientSoundEvent) {
            this.ambientSoundEvent = ambientSoundEvent;
            return this;
        }

        public WaterProperties ambientSoundSource(SoundSource ambientSoundSource) {
            this.ambientSoundSource = ambientSoundSource;
            return this;
        }

        public WaterProperties slopeFindDistance(int slopeFindDistance) {
            this.slopeFindDistance = slopeFindDistance;
            return this;
        }

        public WaterProperties dropOff(int dropOff) {
            this.dropOff = dropOff;
            return this;
        }

        public WaterProperties tickDelay(int tickDelay) {
            this.tickDelay = tickDelay;
            return this;
        }

        public Supplier<Item> bucket() { return bucket; }

        public Supplier<Block> block() { return block; }

        public float heightFactor() { return heightFactor;}

        public int ambientSoundFrequency() { return ambientSoundFrequency; }

        public SoundEvent ambientSoundEvent() { return ambientSoundEvent; }

        public SoundSource ambientSoundSource() { return ambientSoundSource; }

        public int slopeFindDistance() { return slopeFindDistance; }

        public int dropOff() { return dropOff; }

        public int tickDelay() { return tickDelay; }
    }

    public static class LavaProperties {
        private Supplier<Item> bucket = () -> Items.LAVA_BUCKET;
        private Supplier<Block> block = () -> Blocks.LAVA;
        private float heightFactor = 9.0F;
        private int fastTick = 10;
        private int slowTick = 30;
        private Supplier<Block> stone = () -> Blocks.STONE;

        private LavaProperties() {
        }

        public static LavaProperties of() { return new LavaProperties(); }

        public LavaProperties bucket(Supplier<Item> bucket) {
            this.bucket = bucket;
            return this;
        }

        public LavaProperties block(Supplier<Block> block) {
            this.block = block;
            return this;
        }

        public LavaProperties heightFactor(float heightFactor) {
            this.heightFactor = heightFactor;
            return this;
        }

        public LavaProperties fastTick(int fastTick) {
            this.fastTick = fastTick;
            return this;
        }

        public LavaProperties slowTick(int slowTick) {
            this.slowTick = slowTick;
            return this;
        }

        public LavaProperties stone(Supplier<Block> stone) {
            this.stone = stone;
            return this;
        }

        public Supplier<Item> bucket() { return bucket; }

        public Supplier<Block> block() {return block; }

        public float heightFactor() { return heightFactor; }

        public int fastTick() { return fastTick; }

        public int slowTick() { return slowTick; }

        public Supplier<Block> stone() { return stone; }


    }
}
