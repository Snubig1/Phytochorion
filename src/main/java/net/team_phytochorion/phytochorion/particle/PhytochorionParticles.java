package net.team_phytochorion.phytochorion.particle;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.team_phytochorion.phytochorion.Phytochorion;
import net.team_phytochorion.phytochorion.butterfly.ButterflyParticleOption;

import java.util.function.Function;

public class PhytochorionParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Phytochorion.MOD_ID);


    public static final RegistryObject<ParticleType<ButterflyParticleOption>> BUTERFLY_PARTICLES = register("butterfly_particles", false, ButterflyParticleOption.DESERIALIZER, (particle) -> ButterflyParticleOption.CODEC);

    public static void register(IEventBus eventBus){
        PARTICLE_TYPES.register(eventBus);
    }

    private static <T extends ParticleOptions> RegistryObject<ParticleType<T>> register(String pKey, boolean pOverrideLimiter, ParticleOptions.Deserializer<T> pDeserializer, final Function<ParticleType<T>, Codec<T>> pCodecFactory) {
        return PARTICLE_TYPES.register(pKey, () -> new ParticleType<>(pOverrideLimiter, pDeserializer) {
            public Codec<T> codec() {
                return pCodecFactory.apply(this);
            }
        });
    }
}
