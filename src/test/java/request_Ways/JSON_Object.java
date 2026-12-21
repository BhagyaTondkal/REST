package request_Ways;

import static io.restassured.RestAssured.given;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class JSON_Object {
	
	@Test
	public void post() {
		JSONObject jobj = new JSONObject();
		
		jobj.put("createdBy", "suma");
		jobj.put( "status", "Created");
		jobj.put("teamSize", 10);
		jobj.put("projectName", "project10");
		
		given().contentType(ContentType.JSON).body(jobj.toJSONString()).
		when().post("http://49.249.29.6:8084/addProject").
		then().assertThat().statusCode(201).log().all();
	}
	
	@Test
	public void delete() {
		given()
		.delete("http://49.249.29.6:8084/projects/TY_PROJ_1665").then().assertThat().statusCode(204).log().all();		
	}
}

