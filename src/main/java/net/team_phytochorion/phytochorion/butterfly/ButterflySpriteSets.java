package net.team_phytochorion.phytochorion.butterfly;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;


@OnlyIn(Dist.CLIENT)
public class ButterflySpriteSets {
    private List<TextureAtlasSprite> topSprites;
    private List<TextureAtlasSprite> sideSprites;
    private List<TextureAtlasSprite> bottomSprites;

    public TextureAtlasSprite get(float pAngle, int pAge, int pFlapspeed){
        if (pAngle > 45)
        {
            return topSprites.get(pAge/pFlapspeed% topSprites.size());
        } else if (pAngle < -45)
        {
            return sideSprites.get(pAge/pFlapspeed% sideSprites.size());
        } else
        {
            return bottomSprites.get(pAge/pFlapspeed% bottomSprites.size());
        }
    }
    public TextureAtlasSprite get(Vec3 pParticlePos, Vec3 pCameraPos, int pAge, int pFlapspeed){
        Vec3 relativeVector = pParticlePos.vectorTo(pCameraPos);
        double horisontalDistSqr = (relativeVector.x * relativeVector.x + relativeVector.z * relativeVector.z);
        double verticalDistSqr = relativeVector.y * relativeVector.y;
        if (verticalDistSqr > horisontalDistSqr) {
            return get(100, pAge, pFlapspeed);
        }
        else if (verticalDistSqr < horisontalDistSqr*-1) {
            return get(-100, pAge, pFlapspeed);
        }
        else{
            return get(0, pAge, pFlapspeed);
        }
    }

    public void rebind(
            List<TextureAtlasSprite> pTopSprites,
            List<TextureAtlasSprite> pSideSprites,
            List<TextureAtlasSprite> pBottomSprites
    ) {
        this.topSprites = ImmutableList.copyOf(pTopSprites);
        this.sideSprites = ImmutableList.copyOf(pSideSprites);
        this.bottomSprites = ImmutableList.copyOf(pBottomSprites);
    }

}
