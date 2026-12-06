package com.ryderbelserion.loader.fabric;

import com.ryderbelserion.masher.paper.loader.MasherBootstrap;
import com.ryderbelserion.masher.paper.loader.objects.reflection.CustomClassLoader;
import net.fabricmc.api.DedicatedServerModInitializer;

@SuppressWarnings("resource")
public class TemplateLoader implements DedicatedServerModInitializer {

    private static final String BOOTSTRAP_CLASS = "com.ryderbelserion.gradle.fabric.GradleTemplate";
    private static final String JAR_NAME = "fabric.jarinjar";

    private final MasherBootstrap bootstrap;

    public TemplateLoader() {
        final CustomClassLoader classLoader = new CustomClassLoader(getClass().getClassLoader(), JAR_NAME);

        this.bootstrap = classLoader.instantiatePlugin(BOOTSTRAP_CLASS, DedicatedServerModInitializer.class, this);
    }

    @Override
    public void onInitializeServer() {
        this.bootstrap.onEnable();
    }
}