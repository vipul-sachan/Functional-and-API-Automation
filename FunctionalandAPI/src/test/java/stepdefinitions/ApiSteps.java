package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;

public class ApiSteps {

    static Response response;

    @And("user hits login API")
    public void hitLoginAPI() {

        response = given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users/1");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Full Response: " + response.asString());
    }

    @Then("API should return token")
    public void validateToken() {
        assertEquals(200, response.getStatusCode());
    }
}