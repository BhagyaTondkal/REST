package CRUD_With_BDD;

import static io.restassured.RestAssured.given;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class post{
	public static void main(String[] args) {
		
	JSONObject jsonobj = new JSONObject();
	
	jsonobj.put("createdBy", "deepak");
	jsonobj.put( "status", "Created");
	jsonobj.put("teamSize", 10);
	jsonobj.put("projectName", "p4");

	given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
	.when().post("http://49.249.29.6:8084/addProject")
	.then().assertThat().statusCode(201).log().all();
	
	}	
	}

