package com.restassured;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.restassured.files.ReusableMethods;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class OAuth2 {
    @Test
    public void fetchCourses() {
        String tokenRes = given().log().all()
                .formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParam("grant_type", "client_credentials")
                .formParam("scope", "trust")
                .when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath tokenJs = ReusableMethods.rawToJson(tokenRes);
        String token = tokenJs.getString("access_token");
        System.out.println("token is " + token);

        Response coursesRes = given().log().all()
                .queryParam("access_token", token)
                .when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
                .then().log().all()
                .assertThat().body("instructor", org.hamcrest.Matchers.equalTo("RahulShetty"))
                .extract().response();

        coursesRes.prettyPrint();

        JsonPath coursesJs = coursesRes.jsonPath();
        System.out.println(coursesJs.getString("courses.api[0].courseTitle"));
    }
}
