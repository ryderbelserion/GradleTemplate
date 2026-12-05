package com.ryderbelserion.loader;

import com.ryderbelserion.bootstrap.FusionBootstrap;
import com.ryderbelserion.bootstrap.objects.CustomClassLoader;
import org.bukkit.plugin.java.JavaPlugin;

public class TemplateLoader extends JavaPlugin {

    private static final String BOOTSTRAP_CLASS = "com.ryderbelserion.gradle.paper.GradleTemplate";
    private static final String JAR_NAME = "gradle.jarinjar";

    private final FusionBootstrap bootstrap;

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