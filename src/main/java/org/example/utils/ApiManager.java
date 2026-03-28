package org.example.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiManager {

    public ApiManager(String baseURI){

        RestAssured.baseURI = baseURI;

    }

    public Response get(String endpoint, Map<String,String> headers,int userId){
       return given()
               .pathParam("id", userId)
                .headers(headers)
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();


    }
    public Response get(String endpoint, Map<String,String> headers){
        return given()
                .headers(headers)
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();


    }


    public Response post  (String endpoint, Map <String,String> headers, Object body){
        return given()
                .headers(headers)
                .body(body)
                .log().all()
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
public Response delete (String endpoint){
    return given()
            .when()
            .delete(endpoint)
            .then()
            .log().all()
            .extract()
            .response();
}

}
