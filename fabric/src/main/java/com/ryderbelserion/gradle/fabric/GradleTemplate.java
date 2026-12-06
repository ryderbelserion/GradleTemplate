package com.ryderbelserion.gradle.fabric;

import com.ryderbelserion.masher.paper.loader.MasherBootstrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GradleTemplate implements MasherBootstrap {

    private final Logger logger;

    public GradleTemplate() {
        this.logger = LoggerFactory.getLogger("GradleTemplate");
    }

    @Override
    public void onLoad() {
        this.logger.info("Initializing GradleTemplate...");
    }

    @Override
    public void onEnable() {
        this.logger.info("GradleTemplate is enabled!");
    }

    @Override
    public void onDisable() {
        this.logger.info("GradleTemplate is disabled!");
    }

    @Override
    public Object getLoader() {
        return this;
    }
}