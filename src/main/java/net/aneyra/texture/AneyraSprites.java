package net.aneyra.texture;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class AneyraSprites {

    private record SavedSprite(
            int width,
            int height,
            int[] pixels
    ) {}

    private static final Map<Identifier, SavedSprite>
            PERSISTENT_SPRITES = new HashMap<>();

    public static void update(
            Identifier spriteId,
            Consumer<NativeImage> modifier
    ) {
        update(spriteId, modifier, false);

        RenderSystem.assertOnRenderThread();

        TextureAtlas atlas = Minecraft.getInstance()
                .getAtlasManager()
                .getAtlasOrThrow(AtlasIds.BLOCKS);

        TextureAtlasSprite sprite = atlas.getSprite(spriteId);

        if (!sprite.contents().name().equals(spriteId)) {
            throw new IllegalArgumentException(
                    "Unknown sprite: " + spriteId
            );
        }

        NativeImage image = sprite.contents().byMipLevel[0];

        GpuTexture texture = atlas.getTexture();

        modifier.accept(image);

        int x = Math.round(sprite.getU0() * texture.getWidth(0));
        int y = Math.round(sprite.getV0() * texture.getHeight(0));

        RenderSystem.getDevice()
                .createCommandEncoder()
                .writeToTexture(
                        texture,
                        image,
                        0,
                        0,
                        x,
                        y,
                        image.getWidth(),
                        image.getHeight(),
                        0,
                        0
                );
    }

    public static void update(
            Identifier spriteId,
            Consumer<NativeImage> modifier,
            boolean persistent
    ) {
        RenderSystem.assertOnRenderThread();

        TextureAtlas atlas = Minecraft.getInstance()
                .getAtlasManager()
                .getAtlasOrThrow(AtlasIds.BLOCKS);

        TextureAtlasSprite sprite = atlas.getSprite(spriteId);

        if (!sprite.contents().name().equals(spriteId)) {
            throw new IllegalArgumentException(
                    "Unknown sprite: " + spriteId);
        }

        if (sprite.contents().isAnimated()) {
            throw new IllegalArgumentException(
                    "Animated sprite: " + spriteId);
        }

        NativeImage image = sprite.contents().byMipLevel[0];

        modifier.accept(image);

        upload(atlas, sprite, image);

        if (persistent) {
            PERSISTENT_SPRITES.put(
                    spriteId,
                    new SavedSprite(
                            image.getWidth(),
                            image.getHeight(),
                            image.getPixels()
                    )
            );
        } else {
            PERSISTENT_SPRITES.remove(spriteId);
        }
    }

    private static void upload(
            TextureAtlas atlas,
            TextureAtlasSprite sprite,
            NativeImage image
    ) {
        GpuTexture texture = atlas.getTexture();

        int x = Math.round(
                sprite.getU0() * texture.getWidth(0));

        int y = Math.round(
                sprite.getV0() * texture.getHeight(0));

        RenderSystem.getDevice()
                .createCommandEncoder()
                .writeToTexture(
                        texture,
                        image,
                        0,
                        0,
                        x,
                        y,
                        image.getWidth(),
                        image.getHeight(),
                        0,
                        0
                );
    }

    public static void restorePersistentSprites() {
        RenderSystem.assertOnRenderThread();

        if (PERSISTENT_SPRITES.isEmpty()) {
            return;
        }

        TextureAtlas atlas = Minecraft.getInstance()
                .getAtlasManager()
                .getAtlasOrThrow(AtlasIds.BLOCKS);

        PERSISTENT_SPRITES.forEach((spriteId, saved) -> {
            TextureAtlasSprite sprite = atlas.getSprite(spriteId);

            if (!sprite.contents().name().equals(spriteId)
                    || sprite.contents().isAnimated()) {
                return;
            }

            NativeImage image = sprite.contents().byMipLevel[0];

            if (image.getWidth() != saved.width()
                    || image.getHeight() != saved.height()) {
                return;
            }

            for (int y = 0; y < saved.height(); y++) {
                for (int x = 0; x < saved.width(); x++) {
                    image.setPixel(
                            x,
                            y,
                            saved.pixels()[x + y * saved.width()]
                    );
                }
            }

            upload(atlas, sprite, image);
        });
    }
}