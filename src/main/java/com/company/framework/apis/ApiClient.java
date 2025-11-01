package com.company.framework.apis;

import com.github.dockerjava.transport.DockerHttpClient;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiClient {
    public Response get(String endpoint){
        return RestAssured.get(endpoint);
    }

    public Response post(String endpoint, String body){
    return  RestAssured.given().contentType(ContentType.JSON).body(body).post(endpoint);
    }


}
