package com.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restassured.files.Payload;

import io.restassured.path.json.JsonPath;

public class SumValidation {
    
    @Test
    public void sumValidationTest() {
        JsonPath js = new JsonPath(Payload.coursePrice());
        int sizeOfCourse = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        int sum = 0;
        for (int i = 0; i < sizeOfCourse; i++) {
            sum += js.getInt("courses[" + i + "].price") * js.getInt("courses[" + i + "].copies");
        }
        Assert.assertEquals(purchaseAmount, sum," Both are not equal");
    }
}
