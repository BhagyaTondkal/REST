package CRUD_operations_WithBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PUT {
	@Test
	public void Put() {
		
		JSONObject jsonobj = new JSONObject();
		
		jsonobj.put("createdBy", "deepak");
		jsonobj.put( "status", "Created");
		jsonobj.put("teamSize", 10);
		jsonobj.put("projectName", "Apple");

			given().contentType(ContentType.JSON)
			.body(jsonobj.toJSONString())
			.when().put("http://49.249.29.6:8084/projects/TY_PROJ_1246")
			.then()
			.assertThat().statusCode(200)
			.log().all();
			 
		}	
}
