package tests.sportCategory;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.Utils;

import java.io.FileReader;
import java.io.IOException;

public class UpdateSportCategoryTest {

    private String token;
    private String categoryId;

    @BeforeClass
    public void setup() throws Exception {
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        // 1. Baca Token
        try (FileReader reader = new FileReader("src/main/resources/json/token.json")) {
            JSONObject tokenJson = new JSONObject(new JSONTokener(reader));
            token = tokenJson.getString("token");
        }

        // 2. Baca Category ID dari file hasil Create
        try (FileReader reader = new FileReader("src/main/resources/json/category_id.json")) {
            JSONObject idJson = new JSONObject(new JSONTokener(reader));
            categoryId = String.valueOf(idJson.getInt("category_id"));
        }
    }

    @Test
    public void updateSportCategory() {
        JSONObject body = new JSONObject();
        body.put("name", "Updated Name " + Utils.generateRandomTitle());

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(body.toString())
                .when()
                .post("/sport-categories/update/" + categoryId) // Pakai ID dari file
                .then()
                .extract().response();

        System.out.println("Update Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "data saved");
    }
}