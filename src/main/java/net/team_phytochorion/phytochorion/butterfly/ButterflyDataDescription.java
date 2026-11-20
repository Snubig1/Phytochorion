package net.team_phytochorion.phytochorion.butterfly;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ButterflyDataDescription {
    static public Map<Block, ResourceLocation[]> descriptionMap = new HashMap<>();

    public final ResourceLocation butterflyParticle;
    public final List<Block> blocks;


    public static final  Codec<ButterflyDataDescription> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    ResourceLocation.CODEC.fieldOf("butterfly_particle").forGetter((ButterflyDataDescription description) -> description.butterflyParticle),
                    BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("blocks").forGetter((ButterflyDataDescription description) -> description.blocks)
            ).apply(instance, ButterflyDataDescription::new)
    );

    public ButterflyDataDescription(ResourceLocation pButterflyParticle, List<Block> pBlockstates) {
        butterflyParticle = pButterflyParticle;
        blocks = pBlockstates;
    }
}
