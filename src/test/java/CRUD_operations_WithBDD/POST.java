package CRUD_operations_WithBDD;
import org.json.simple.JSONObject;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class POST{
	public static void main(String[] args) {
	JSONObject jsonobj = new JSONObject();
	
	jsonobj.put("createdBy", "deepak");
	jsonobj.put( "status", "Created");
	jsonobj.put("teamSize", 10);
	jsonobj.put("projectName", "p10");

	given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
	.when().post("http://49.249.29.6:8084/addProject");
	
	
	
	}
	
	}
		
	
