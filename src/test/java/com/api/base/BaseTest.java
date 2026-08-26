package com.api.base;

import com.api.specs.RequestResponseSpecs;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

    protected static Properties properties;
    protected RequestSpecification requestSpec;
    protected String baseUrl;

    @BeforeClass
    public void setup() {
        try {
            String path = System.getProperty("user.dir") + "/src/main/resources/config.properties";
            FileInputStream fis = new FileInputStream(path);
            properties = new Properties();
            properties.load(fis);
            baseUrl = properties.getProperty("base.url");
            requestSpec = RequestResponseSpecs.getRequestSpec(baseUrl);
            RestAssured.baseURI = baseUrl;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
        }
    }
}
