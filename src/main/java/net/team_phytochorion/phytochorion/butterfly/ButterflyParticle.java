package net.team_phytochorion.phytochorion.butterfly;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;


public class ButterflyParticle extends TextureSheetParticle {
    private final ButterflySpriteSets sprites;

    protected ButterflyParticle(ClientLevel pLevel, double pX, double pY, double pZ, ButterflySpriteSets pSprites) {
        super(pLevel, pX, pY, pZ);

        this.xd = pX;
        this.yd = pY;
        this.zd = pZ;

        this.friction = 1f;
        this.gravity = -0.1F;
        this.quadSize = 0.5f;
        this.lifetime = 100;
        this.sprites = pSprites;

        this.rCol = 1f;
        this.gCol = 1f;
        this.bCol = 1f;




    }

    public void tick() {

        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            this.xo = this.x;
            this.yo = this.y;
            this.zo = this.z;

            //this.setSprite(sprites.get(this.age%10, 10));
            move(0, 0, 0);
        }
    }


    public void render(VertexConsumer pBuffer, Camera pRenderInfo, float pPartialTicks)
    {
        this.setSprite(sprites.get(getPos(), pRenderInfo.getPosition(), age, 10));
        super.render(pBuffer, pRenderInfo, pPartialTicks);
        getPos();
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType>{
        private final ButterflySpriteSets spriteSet;

        public Provider(ButterflySpriteSets spriteSet) {
            this.spriteSet = spriteSet;
        }


        @Override
        public Particle createParticle(SimpleParticleType pType, ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ButterflyParticle(pLevel, pX, pY, pZ, this.spriteSet);
        }
    }
}
