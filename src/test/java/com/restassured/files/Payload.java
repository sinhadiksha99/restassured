package com.restassured.files;

public class Payload {
  public static String addPlace() {
    String payload = """
        {
          "location": {
            "lat": -38.383494,
            "lng": 33.427362
          },
          "accuracy": 50,
          "name": "Frontline house",
          "phone_number": "(+91) 983 893 3937",
          "address": "29, side layout, cohen 09",
          "types": [
            "shoe park",
            "shop"
          ],
          "website": "http://google.com",
          "language": "French-IN"
        }
        """;

    return payload;

  }

  public static String coursePrice() {
    String payload = """
        {
            "dashboard": {
                "purchaseAmount": 910,
                "website": "rahulshettyacademy.com"
            },
            "courses": [
                {
                    "title": "Selenium Python",
                    "price": 50,
                    "copies": 6

                },
                {
                    "title": "Cypress",
                    "price": 40,
                    "copies": 4

                },

                {
                    "title": "RPA",
                    "price": 45,
                    "copies": 10
                }
            ]
        }""";
    return payload;
  }

  public static String addBook(String isbn, String aisle) {
    String payload = """
          {
            "name":"Learn Appium Automation with Java",
            "isbn":"%s",
            "aisle":"%s",
            "author":"John foe"
            }
        """.formatted(isbn, aisle);
    return payload;
  }

  public static String deleteBook(String id) {
    String payload = """
        {
         "ID" : "%s"
        }
        """.formatted(id);
    return payload;

  }

}
