package org.example.api.clients;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class BaseClient {

    protected final String baseUrl;
    protected final ContentType contentType;

    public BaseClient(String url, ContentType contentType) {
        this.baseUrl = url;
        this.contentType = contentType;
    }

    public RequestSpecification prepareRequest() {
        return given()
                .relaxedHTTPSValidation()
                .baseUri(baseUrl)
                .contentType(contentType)
                .accept(contentType);
    }
}
