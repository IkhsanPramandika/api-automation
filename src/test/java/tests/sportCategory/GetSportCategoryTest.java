package tests.sportCategory;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.io.FileReader;

public class GetSportCategoryTest {

    private String token;

    @BeforeClass
    public void setup() throws Exception {
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");
        try (FileReader reader = new FileReader("src/main/resources/json/token.json")) {
            JSONObject tokenJson = new JSONObject(new JSONTokener(reader));
            token = tokenJson.getString("token");
        }
    }

    @Test
    public void getSportCategories() {
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .when()
                .get("/sport-categories?is_paginate=false&per_page=&page=")
                .then()
                .extract().response();

        System.out.println("Get Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}