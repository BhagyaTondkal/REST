package CRUD_operations_WithoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GET {
	@Test
	public void Get() {
		Response resp =RestAssured.get("http://49.249.29.6:8084/projects");
		 resp.then().log().all();
		 resp.then().assertThat().statusCode(200);	
	}

}
