package com.restassured;

import com.restassured.files.Payload;

import io.restassured.path.json.JsonPath;

public class NestedJson {
    public static void main(String args[]) {
        JsonPath js = new JsonPath(Payload.coursePrice());
        int sizeOfCourse = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        String titleOfFirstCourse = js.getString("courses[0].title");
        int sum = 0;
        for (int i = 0; i < sizeOfCourse; i++) {
            System.out.print(js.get("courses["+i+"].title").toString());
            System.out.println(" "+js.getInt("courses["+i+"].price"));
            sum+=js.getInt("courses["+i+"].price")*js.getInt("courses["+i+"].copies");
        }

        for (int i = 0; i < sizeOfCourse; i++) {
            String title = js.getString("courses["+i+"].title");
            if(title.equals("RPA")){
                System.out.println("Number of copies: "+js.getInt("courses["+i+"].copies"));
                break;
            }
        }
        if(sum == purchaseAmount){
            System.out.println(sum+" "+purchaseAmount+" Both are equal");
        }
    }

}
