package net.aneyra.fluid;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;

public class AneyraFluidProperties {

    private AneyraFluidProperties() {
    }

    public static class LavaProperties {
        Supplier<Item> bucket = () -> Items.LAVA_BUCKET;
        Supplier<Block> block = () -> Blocks.LAVA;
        float heightFactor = 9.0F;
        int fastTick = 10;
        int slowTick = 30;
        Block stone = Blocks.STONE;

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

        public LavaProperties stone(Block stone) {
            this.stone = stone;
            return this;
        }

        public Supplier<Item> bucket() { return bucket; }

        public Supplier<Block> block() {return block; }

        public float heightFactor() { return heightFactor; }

        public int fastTick() { return fastTick; }

        public int slowTick() { return slowTick; }

        public Block stone() { return stone; }


    }
}
