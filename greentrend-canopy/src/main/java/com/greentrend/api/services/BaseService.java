package com.greentrend.api.services;

import com.greentrend.api.utils.ConfigManager;
import com.greentrend.api.utils.EnvironmentConfig;
import com.greentrend.api.utils.TokenManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseService {

    protected RequestSpecification getRequestSpec() {
        EnvironmentConfig config = ConfigManager.getConfig();
        String token = TokenManager.getInstance().getToken();

        return new RequestSpecBuilder()
                .setBaseUri(config.apiBaseUrl())
                .addHeader("Authorization", "Bearer " + token)
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
}
