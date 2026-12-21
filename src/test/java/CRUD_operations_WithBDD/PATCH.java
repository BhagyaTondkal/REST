package CRUD_operations_WithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;


public class PATCH {
	@Test
public void patch_() {
		
		JSONObject jsonobj = new JSONObject();
		jsonobj.put("projectName", "me");

			 given()
			 .contentType(ContentType.JSON)
			 .body(jsonobj.toJSONString())
			 .when().patch("http://49.249.29.6:8084/projects/TY_PROJ_1246")
			 .then().log().all();
			 
			 
			
		}	
}
