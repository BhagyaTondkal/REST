package CRUD_operations_WithoutBDD;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class POST {
	@Test
	public void Post() {
		
	JSONObject jsonobj = new JSONObject();
	
	jsonobj.put("createdBy", "deepak");
	jsonobj.put( "status", "Created");
	jsonobj.put("teamSize", 10);
	jsonobj.put("projectName", "Tek1");

		 RequestSpecification req = RestAssured.given();
		 req.contentType(ContentType.JSON);
		 req.body(jsonobj.toJSONString());
		 
		Response resp = req.post("http://49.249.29.6:8084/addProject");
		 resp.then().log().all();
		 resp.then().assertThat().statusCode(201);
	}
}
