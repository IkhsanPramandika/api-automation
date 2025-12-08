package tests.sportCategory;

import body.sportCategory.CreateSportCategoryBody;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CreateSportCategoryTest {

    private String token;

    @BeforeClass
    public void setup() throws Exception {
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");
        // Baca token
        try (FileReader reader = new FileReader("src/main/resources/json/token.json")) {
            JSONObject tokenJson = new JSONObject(new JSONTokener(reader));
            token = tokenJson.getString("token");
        }
    }

    @Test
    public void createSportCategory() throws IOException {
        CreateSportCategoryBody bodyHelper = new CreateSportCategoryBody();

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(bodyHelper.getBody().toString())
                .when()
                .post("/sport-categories/create")
                .then()
                .extract().response();

        System.out.println("Create Response: " + response.asString());

        // Validasi
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "data saved");

        // Simpan ID
        String newId = response.jsonPath().getString("result.id");
        System.out.println("Generated ID: " + newId);

        JSONObject json = new JSONObject();
        json.put("category_id", newId);

        try (FileWriter file = new FileWriter("src/main/resources/json/category_id.json")) {
            file.write(json.toString(4));
            file.flush();
        }
    }
}