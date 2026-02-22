package com.codenicollas.justplains;

import net.minecraft.server.v1_8_R3.BiomeBase;
import org.bukkit.plugin.java.JavaPlugin;

public class JustPlainsPlugin extends JavaPlugin {

    @Override
    public void onLoad() {
        this.replaceBiomes();
    }

    private void replaceBiomes() {
        BiomeBase[] biomes = BiomeBase.getBiomes();

        for (int i = 0; i < biomes.length; i++) {
            BiomeBase biome = biomes[i];

            if (biome != null) {
                if (biome.id != BiomeBase.HELL.id && biome.id != BiomeBase.SKY.id && biome.id != BiomeBase.PLAINS.id) {
                    biomes[i] = BiomeBase.PLAINS;
                }
            }
        }
    }
}