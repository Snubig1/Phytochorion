package net.team_phytochorion.phytochorion.butterfly;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import net.team_phytochorion.phytochorion.particle.PhytochorionParticles;

import java.util.Locale;

public class ButterflyParticleOption implements ParticleOptions {
    public static final Codec<ButterflyParticleOption> CODEC = RecordCodecBuilder.create((instance) -> {
        return instance.group(ResourceLocation.CODEC.fieldOf("butterfly").forGetter((description) -> {
            return description.butterfly;
        })).apply(instance, ButterflyParticleOption::new);
    });


    public static final ParticleOptions.Deserializer<ButterflyParticleOption> DESERIALIZER = new ParticleOptions.Deserializer<>() {
        public ButterflyParticleOption fromCommand(ParticleType<ButterflyParticleOption> pParticleType, StringReader pStringReader) throws CommandSyntaxException {
            pStringReader.expect(' ');
            ResourceLocation resourceLocation = ResourceLocation.parse(pStringReader.readString());
            return new ButterflyParticleOption(resourceLocation);
        }

        public ButterflyParticleOption fromNetwork(ParticleType<ButterflyParticleOption> p_235964_, FriendlyByteBuf pBuffer) {
            return new ButterflyParticleOption(pBuffer.readResourceLocation());
        }
    };

    private final ResourceLocation butterfly;

    public ButterflyParticleOption(ResourceLocation pButterfly) {
        this.butterfly = pButterfly;
    }

    public ParticleType<?> getType() {
        return PhytochorionParticles.BUTERFLY_PARTICLES.get();
    }

    public void writeToNetwork(FriendlyByteBuf pBuffer) {
        pBuffer.writeResourceLocation(this.butterfly);
    }


    public String writeToString() {
        return String.format(Locale.ROOT, "%s %s", ForgeRegistries.PARTICLE_TYPES.getKey(this.getType()), this.butterfly.toString());
    }
}
