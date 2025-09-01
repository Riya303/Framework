package apiTests;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class ErrorCheck {

    public static void main(String[] args) {
         
        RestAssured.baseURI = "https://reqres.in";

       Response response = given()
                .log().all()
                .queryParam("page", 2) // just the query param, nothing else
        .when()
                .get("/api/users")
        .then()
                .log().all()
                .statusCode(200) // should pass now
                .extract()
                .response();

        System.out.println("\n=== Response Body ===");
        System.out.println(response.asPrettyString());
    }
}

