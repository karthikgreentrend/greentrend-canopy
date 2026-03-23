package com.greentrend.api.utils;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "classpath:config.properties"
})
public interface EnvironmentConfig extends Config {

    @Key("api.base.url")
    @DefaultValue("https://api.greentrend.local/v1")
    String apiBaseUrl();

    @Key("oauth.token.url")
    @DefaultValue("https://auth.greentrend.local/oauth/token")
    String oauthTokenUrl();

    @Key("oauth.client.id")
    @DefaultValue("test-client-id")
    String oauthClientId();

    @Key("oauth.client.secret")
    @DefaultValue("test-client-secret")
    String oauthClientSecret();
}
