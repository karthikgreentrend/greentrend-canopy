package com.greentrend.api.utils;

import org.aeonbits.owner.ConfigFactory;

public class ConfigManager {
    private static EnvironmentConfig config;

    private ConfigManager() {
    }

    public static EnvironmentConfig getConfig() {
        if (config == null) {
            config = ConfigFactory.create(EnvironmentConfig.class);
        }
        return config;
    }
}
