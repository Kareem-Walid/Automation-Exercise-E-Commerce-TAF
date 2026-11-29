package com.automation.exercise.apis;

import com.automation.exercise.utils.dataReader.PropertyReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class Builder {

    private static final String baseURI = PropertyReader.getProperty("baseURL_API");

    public static RequestSpecification getUserManagementRequestSpecification(Map<String, ?> formParams){

        return new RequestSpecBuilder().setBaseUri(baseURI)
                .setContentType(ContentType.URLENC)
                .addFormParams(formParams)
                .build();
    }


}
