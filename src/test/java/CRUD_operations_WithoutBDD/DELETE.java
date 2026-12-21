package CRUD_operations_WithoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DELETE {
	@Test
	public void Get() {
		Response resp =RestAssured.delete("http://49.249.29.6:8084/projects/TY_PROJ_1244");
		 resp.then().log().all();
		 resp.then().assertThat().statusCode(204);	
	}

	
	

}
