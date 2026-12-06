package com.ryderbelserion.gradle.paper;

import com.ryderbelserion.masher.paper.loader.MasherBootstrap;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bukkit.plugin.java.JavaPlugin;

public class GradleTemplate implements MasherBootstrap {

    private final ComponentLogger logger;
    private final JavaPlugin plugin;

    public GradleTemplate(final JavaPlugin plugin) {
        this.plugin = plugin;
        this.logger = this.plugin.getComponentLogger();
    }

    @Override
    public void onEnable() {
        this.logger.warn("We have enabled!");
    }

    @Override
    public void onDisable() {
        this.logger.warn("We have disabled!");
    }

    @Override
    public void onLoad() {
        this.logger.warn("We have loaded!");
    }

    @Override
    public JavaPlugin getLoader() {
        return this.plugin;
    }
}