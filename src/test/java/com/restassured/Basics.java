package com.restassured;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

public class Basics {
    public static void main(String args[]) throws IOException {
        // validate if add place api is working as expected
        // String payload = Payload.addPlace();
        String payload = new String(Files.readAllBytes(Paths.get("src/test/java/com/restassured/files/addPlace.json")));

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body(payload).when().post("maps/api/place/add/json").then().log().all().assertThat().statusCode(200)
                .body("scope", equalTo("APP"))
                .header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
        JsonPath js = new JsonPath(response);
        String place_id = js.getString("place_id");
        System.out.println(place_id);

        // update place
        String address = "70 winter walk, USA";
        String putPayload = """
                {
                  "place_id": "%s",
                  "address": "%s",
                  "key": "qaclick123"
                }
                """.formatted(place_id, address);
        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json").body(putPayload)
                .when().put("maps/api/place/update/json").then().log().all().assertThat().statusCode(200);

        // get place to verify updated address
        String actualAddress = given().log().all().queryParams("key", "qaclick123", "place_id", place_id).when()
                .get("maps/api/place/get/json").then().log().all().assertThat().body("address", equalTo(address))
                .extract().jsonPath().getString("address");
        Assert.assertEquals(actualAddress, address);
    }
}
