package net.mehvahdjukaar.amendments.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ColorParticleOption;

public class DyePoofParticle extends TextureSheetParticle {

    private final SpriteSet sprites;


    protected DyePoofParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed,
                              ColorParticleOption color, SpriteSet sprites) {
        super(level, x, y, z);
        this.gravity = 0;
        this.friction = 0.9F;
        this.sprites = sprites;
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        float f = this.random.nextFloat() * 0.3F + 0.7F;
        this.rCol = color.getRed() * f;
        this.gCol = color.getGreen() * f;
        this.bCol = color.getBlue() * f;
        this.quadSize = 0.1F * (this.random.nextFloat() * 0.4F + 0.8F);
        this.lifetime = (int) (16.0 / ((double) this.random.nextFloat() * 0.8 + 0.2)) + 2;

        this.setSpriteFromAge(sprites);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(this.sprites);
    }

    public static class Provider implements ParticleProvider<ColorParticleOption> {

        private final SpriteSet sprites;


        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(ColorParticleOption color, ClientLevel level, double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed) {
            return new DyePoofParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, color, this.sprites);
        }
    }
}
