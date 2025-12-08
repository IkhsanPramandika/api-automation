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

public class DeleteSportCategoryTest {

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

        // 2. Baca Category ID yang mau dihapus
        try (FileReader reader = new FileReader("src/main/resources/json/category_id.json")) {
            JSONObject idJson = new JSONObject(new JSONTokener(reader));
            categoryId = String.valueOf(idJson.getInt("category_id"));
        }
    }

    @Test
    public void deleteSportCategory() {
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .when()
                .delete("/sport-categories/delete/" + categoryId)
                .then()
                .extract().response();

        System.out.println("Delete Response: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "Data deleted successfully");
    }
}