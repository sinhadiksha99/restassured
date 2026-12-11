package com.restassured;

import org.testng.annotations.Test;

import com.restassured.files.ReusableMethods;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class JiraTest {

   @Test
   public void createBugWithAttachment() {
      RestAssured.baseURI = "https://sinhadiksha99.atlassian.net";
      String payload = """
                        {
                "fields": {
                   "project":
                   {
                      "key": "SCRUM"
                   },
                   "summary": "Dropdown not working will add attachment",
                   "issuetype": {
                      "name": "Bug"
                   }
               }
            }""";
      String createIssueRes = given().log().all().headers("Authorization",
            "Basic c2luaGFkaWtzaGE5OUBnbWFpbC5jb206QVRBVFQzeEZmR0Ywelg4TlhrYk1BOTYwM0tmeWlsMDJXZGs0Znk3eFlrTDBSOUE1ZEprNThsdWJFREZrZXJ0SUFjcV8tdjRGdnJDcXluenFldG1XQTJrVy1zcUFDd2dfb2FMWFpsd18tZkp1VWFrd211QTJaWDdYcFZycnVoQkVMZlN6TEpQYU0yYjFjd2tiVWwxNUtXcVBGYUdjMWttRDJCU1ZvaTlaZWxqUS16VVgzZHN4cXFzPTNGMENFQzAz",
            "Content-Type", "application/json")
            .queryParams("updateHistory", true, "applyDefaultValues", true, "skipAutoWatch", true).body(payload).when()
            .post("rest/api/3/issue").then().log().all().assertThat().statusCode(201).extract().response().asString();
      JsonPath js = ReusableMethods.rawToJson(createIssueRes);
      String id = js.getString("id");

      // add attachment
      given().log().all().pathParam("issueId", id).headers("Authorization",
            "Basic c2luaGFkaWtzaGE5OUBnbWFpbC5jb206QVRBVFQzeEZmR0Ywelg4TlhrYk1BOTYwM0tmeWlsMDJXZGs0Znk3eFlrTDBSOUE1ZEprNThsdWJFREZrZXJ0SUFjcV8tdjRGdnJDcXluenFldG1XQTJrVy1zcUFDd2dfb2FMWFpsd18tZkp1VWFrd211QTJaWDdYcFZycnVoQkVMZlN6TEpQYU0yYjFjd2tiVWwxNUtXcVBGYUdjMWttRDJCU1ZvaTlaZWxqUS16VVgzZHN4cXFzPTNGMENFQzAz",
            "X-Atlassian-Token", "no-check")
            .multiPart("file", new File("/Users/dikshasinha/Downloads/images.jpeg")).when()
            .post("rest/api/3/issue/{issueId}/attachments").then().log().all().assertThat().statusCode(200).extract()
            .response().asString();

   }
}
