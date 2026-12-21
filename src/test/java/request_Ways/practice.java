package request_Ways;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import com.google.gson.JsonObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class practice {
	
	String baseURI = "";
	String projectid;
	
	@Test 
	public void post() {
		JSONObject obj = new JSONObject();
		
		obj.put(obj, obj);
		obj.put(obj, obj);
		obj.put(obj, obj);
		obj.put(obj, obj);
		
		Response res = given().contentType(ContentType.JSON).body(obj.toString())
				.when().post("")
				.then().statusCode(201).extract().response();
		
		projectid = res.jsonPath().getString("projectid");
		System.out.println();
			
	}
	
	
	
	
	
}