package practice;

import com.google.gson.JsonObject;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import request_Ways.JSON_Object;

import static io.restassured.RestAssured.*;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class crud{

    @Test
    public void request() {

        JSONObject json = new JSONObject();

        json.put("accessToken", "YOUR_GENERATED_ACCESS_TOKEN");

        String token = (String) json.get("accessToken");

        System.out.println("Token: " + token);

        given()
            .header("Authorization", "Bearer " + token)

        .when()
            .get("https://dummyjson.com/auth/me")

        .then()
            .statusCode(200)
            .log().all();
    } 	
	}        

