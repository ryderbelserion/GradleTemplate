package com.ryderbelserion.paper;

import org.bukkit.plugin.java.JavaPlugin;

public class GradleTemplate extends JavaPlugin {

    @Override
    public void onEnable() {
        getComponentLogger().warn("The mod is ready!");
    }
}