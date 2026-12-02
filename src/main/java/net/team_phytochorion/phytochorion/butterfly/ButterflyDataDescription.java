package net.team_phytochorion.phytochorion.butterfly;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;
import net.team_phytochorion.phytochorion.misc.PhytochorionRegistries;

import java.util.*;

public class ButterflyDataDescription {
    static public HashMap<Block, HashMap<BlockState, List<ResourceLocation>>> descriptionMap = new HashMap<>();

    public final ResourceLocation butterflyParticle;
    public final List<Block> blocks;
    public final List<BlockState> blockStates;


    public static final  Codec<ButterflyDataDescription> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                    ResourceLocation.CODEC.fieldOf("butterfly_particle").forGetter((ButterflyDataDescription description) -> description.butterflyParticle),
                    ForgeRegistries.BLOCKS.getCodec().listOf().optionalFieldOf("blocks", Collections.emptyList()).forGetter((ButterflyDataDescription description) -> description.blocks),
                    BlockState.CODEC.listOf().optionalFieldOf("block_states",  Collections.emptyList()).forGetter((ButterflyDataDescription description) -> description.blockStates)
            ).apply(instance, ButterflyDataDescription::new)
    );

    public ButterflyDataDescription(ResourceLocation pButterflyParticle, List<Block> pBlocks, List<BlockState> pBlockStates) {
        butterflyParticle = pButterflyParticle;
        blocks = pBlocks;
        blockStates = pBlockStates;
    }

    public static void MapDesriptions(MinecraftServer pServer){
        System.out.println("£££££££££££££££££££");
        for (ButterflyDataDescription description : pServer.registryAccess().registryOrThrow(PhytochorionRegistries.BUTTERFLIES)){
            for (Block block : description.blocks){
                descriptionMap
                        .computeIfAbsent(block, pBlock -> new HashMap<>())
                        .computeIfAbsent(null, pBlockState -> new ArrayList<>())
                        .add(description.butterflyParticle);
            }
            for (BlockState blockState : description.blockStates){
                descriptionMap
                        .computeIfAbsent(blockState.getBlock(), pBlock -> new HashMap<>())
                        .computeIfAbsent(blockState, pBlockState -> new ArrayList<>())
                        .add(description.butterflyParticle);

            }
        }
    }
}
