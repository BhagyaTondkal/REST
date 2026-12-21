package request_Ways;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import pojo_class.POJO;

public class By_POJO_Class {
	@Test
	public void pojo() {
		
		POJO p = new POJO("suma", "project3", "Created", 5);
		
		given().contentType(ContentType.JSON).body(p)
        .when().post("http://49.249.29.6:8084/addProject")
        .then().assertThat().statusCode(201).log().all();		
	}

	@Test
	public void delete() {
		given().delete("http://49.249.29.6:8084/projects/TY_PROJ_1680").then().assertThat().statusCode(204).log().all();		
	}
}
