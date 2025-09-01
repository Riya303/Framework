package apiTests;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclasses.GetUsers;
import pojoclasses.RegisterRequest;
import pojoclasses.UserResponse;

public class ReqRes{
    
    RegisterRequest requestBody = new RegisterRequest("morpheus", "leader");

    @Test
    public void checkGetRequest(){
        RestAssured.baseURI = "https://reqres.in";
       Response response = given()
                .queryParam("page", 2)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract().response();

        System.out.println(response.getTime());
        
    }

    @Test
    public void checkGetRequestQueryParam(){

    Response response = RestAssured
                .given().queryParam("page",2)
                .when()
                .get("https://reqres.in/api/users").then()
                    .statusCode(200)  
                    .extract().response();

        System.out.println("Status Code: " + response.statusCode());
        String firstName = response.jsonPath().getString("data.find { it.id==8 }.first_name");
        System.out.println("First Name of User with ID 8: " + firstName);
        Assert.assertEquals(firstName, "Lindsay");
        
    }

    @Test
    public void checkPostRequest(){
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Riya");
        requestBody.put("job", "QA Engineer");

        // Make the POST request
        Response response = RestAssured.given()
                .baseUri("https://reqres.in")
                .basePath("/api/users")
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post();

    
    }

     @Test
    public void checkGetRequestWithPojo(){
        RestAssured.baseURI = "https://reqres.in/";

        Response response = RestAssured
                .given().queryParam("page",2)
                .when()
                .get("/api/users").then().extract().response();

        
         if (response.statusCode() == 200) {
        // Success — Deserialize into your main POJO
        UserResponse userResponse = response.as(UserResponse.class);

        // Loop and check for ID = 8
        for (GetUsers user : userResponse.getData()) {
            if (user.getId() == 8) {
                System.out.println("User ID 8 found: " + user.getFirstName());
            }
        }
    } else {
        // Error — just print the response body
        System.out.println("Error Response: " + response.asPrettyString());
    }

    }  

    @Test
    public void checkEmail(){
        Response response = RestAssured.given().queryParam("page",2).when().get("https://reqres.in/api/users").then().
        statusCode(200).extract().response();
        List<String> emails = response.jsonPath().getList("data.email");
        for(String email: emails){
            Assert.assertTrue(email.endsWith("@reqres.in"));
        }
    }

    @Test
    public void checkIdNotNull(){
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", "Riya");
        payload.put("job", "QA Engineer");
        Response response = RestAssured.given()
                .baseUri("https://reqres.in")
                .basePath("/api/users")
                .contentType("application/json")
                .body(requestBody).when().post().
        then().statusCode(200).extract().response();
        assert(response.jsonPath().get("id")!=null);
    }
}
