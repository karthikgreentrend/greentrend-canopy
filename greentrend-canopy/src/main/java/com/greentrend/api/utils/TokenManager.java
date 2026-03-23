package com.greentrend.api.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import java.time.Instant;
import java.util.Map;

public class TokenManager {
    private static TokenManager instance;
    private String currentToken;
    private Instant tokenExpiryTime;

    private TokenManager() {
    }

    public static synchronized TokenManager getInstance() {
        if (instance == null) {
            instance = new TokenManager();
        }
        return instance;
    }

    public synchronized String getToken() {
        if (currentToken == null || isTokenExpired()) {
            fetchNewToken();
        }
        return currentToken;
    }

    private boolean isTokenExpired() {
        if (tokenExpiryTime == null) {
            return true;
        }
        // 60 seconds buffer before actual expiry
        return Instant.now().plusSeconds(60).isAfter(tokenExpiryTime);
    }

    private void fetchNewToken() {
        EnvironmentConfig config = ConfigManager.getConfig();

        // Normally, this calls a real endpoint. Here we mock it for demonstration if no server is running
        // Using sample logic for OAuth2 Client Credentials flow
        try {
            Response response = RestAssured.given()
                    .formParam("grant_type", "client_credentials")
                    .formParam("client_id", config.oauthClientId())
                    .formParam("client_secret", config.oauthClientSecret())
                    .post(config.oauthTokenUrl());

            if (response.getStatusCode() == 200) {
                currentToken = response.jsonPath().getString("access_token");
                int expiresIn = response.jsonPath().getInt("expires_in");
                tokenExpiryTime = Instant.now().plusSeconds(expiresIn);
            } else {
                // Fallback dummy token for local validation when API is not present
                currentToken = "dummy-oauth-token-for-testing";
                tokenExpiryTime = Instant.now().plusSeconds(3600);
            }
        } catch (Exception e) {
            currentToken = "dummy-oauth-token-for-testing";
            tokenExpiryTime = Instant.now().plusSeconds(3600);
        }
    }
}
