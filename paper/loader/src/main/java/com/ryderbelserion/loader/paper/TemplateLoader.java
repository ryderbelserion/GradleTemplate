package com.ryderbelserion.loader.paper;

import com.ryderbelserion.masher.paper.loader.MasherBootstrap;
import com.ryderbelserion.masher.paper.loader.objects.reflection.CustomClassLoader;
import org.bukkit.plugin.java.JavaPlugin;

public class TemplateLoader extends JavaPlugin {

    private static final String BOOTSTRAP_CLASS = "com.ryderbelserion.gradle.paper.GradleTemplate";
    private static final String JAR_NAME = "paper.jarinjar";

    private final MasherBootstrap bootstrap;

    @SuppressWarnings("resource")
    public TemplateLoader() {
        final CustomClassLoader classLoader = new CustomClassLoader(getClass().getClassLoader(), JAR_NAME);

        this.bootstrap = classLoader.instantiatePlugin(BOOTSTRAP_CLASS, JavaPlugin.class, this);
    }

    @Override
    public void onLoad() {
        this.bootstrap.onLoad();
    }

    @Override
    public void onEnable() {
        this.bootstrap.onEnable();
    }

    @Override
    public void onDisable() {
        this.bootstrap.onDisable();
    }
}