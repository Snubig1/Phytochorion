package net.team_phytochorion.phytochorion.butterfly;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public class ButterflyParticleMannager extends SimpleJsonResourceReloadListener {
    private Map<ResourceLocation, ButterflyParticleDescription> descriptionMap = new HashMap<>();
    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();

    public ButterflyParticleMannager() {
        super(GSON, "butterflies");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> pObject, ResourceManager pResourceManager, ProfilerFiller pProfiler) {

        for(Map.Entry<ResourceLocation, JsonElement> entry : pObject.entrySet())
        {
            System.out.println("????????????????????????????????");
            descriptionMap.put(entry.getKey(), ButterflyParticleDescription.fromJson(entry.getValue().getAsJsonObject()));
            ButterflyParticleDescription.fromJson(entry.getValue().getAsJsonObject()).write();
        }
    }
}
