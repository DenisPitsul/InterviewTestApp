package org.example.api.base;

import io.restassured.RestAssured;
import org.example.api.http.RestClient;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class BaseTest {
    protected SoftAssert softAssert;

    @BeforeClass(alwaysRun = true)
    public void baseSetup() {
        RestAssured.requestSpecification = RestClient.spec();
    }

    @BeforeMethod
    public void initSoftAssert() {
        softAssert = new SoftAssert();
    }
}
