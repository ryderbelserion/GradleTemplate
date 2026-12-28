package com.ryderbelserion.fabric;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GradleTemplate implements ModInitializer {

    private final Logger logger;

    public GradleTemplate() {
        this.logger = LoggerFactory.getLogger("GradleTemplate");
    }

    @Override
    public void onInitialize() {
        this.logger.warn("The mod is ready!");
    }
}