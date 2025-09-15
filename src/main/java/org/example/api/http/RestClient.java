package org.example.api.http;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.example.config.Config;

import static io.restassured.RestAssured.config;

public final class RestClient {
    private static final RequestSpecification SPEC;

    static {
        RestAssuredConfig restCfg = config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", Config.connectTimeoutMs())
                        .setParam("http.socket.timeout", Config.readTimeoutMs()));


        SPEC = new RequestSpecBuilder()
                .setBaseUri(Config.baseUrl())
                .setBasePath(Config.apiRoot())
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .addFilter(new AllureRestAssured())
                .setConfig(restCfg)
                .build();
    }

    private RestClient() {}

    public static RequestSpecification spec() {
        return SPEC;
    }
}
