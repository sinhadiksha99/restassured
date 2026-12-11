package com.restassured;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.restassured.files.Payload;
import com.restassured.files.ReusableMethods;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {

    @Test(dataProvider = "getData")
    public void addBook(String isbn, String aisle) {
        // add book
        RestAssured.baseURI = "http://216.10.245.166";
        String response = given().log().all().body(Payload.addBook(isbn, aisle))
                .header("Content-Type", "application/json").when()
                .post("/Library/Addbook.php").then().log().all().assertThat().statusCode(200).extract().response()
                .asString();
        JsonPath js = ReusableMethods.rawToJson(response);
        String id = js.getString("ID");
        System.out.print(id);

        // delete book
        String delResponse = given().log().all().body(Payload.deleteBook(id)).header("Content-Type", "application/json")
                .when()
                .post("/Library/DeleteBook.php").then().log().all().assertThat().statusCode(200).extract().asString();
        JsonPath jsdel = ReusableMethods.rawToJson(delResponse);
        String responseMsg = jsdel.getString("msg");
        Assert.assertEquals(responseMsg, "book is successfully deleted");
    }

    @DataProvider
    public Object[][] getData() {
        // each row = {isbn, aisle}
        return new Object[][] {
                { "ojfwty", "9363" },
                { "cwetee", "4253" },
                { "okmfet", "533" }
        };
    }

}
