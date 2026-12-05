package com.ryderbelserion.bootstrap;

public interface FusionBootstrap {

    void onLoad();

    default void onEnable() {}

    default void onDisable() {}

    Object getLoader();

}