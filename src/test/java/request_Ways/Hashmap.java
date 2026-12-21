package request_Ways;
import static io.restassured.RestAssured.given;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class Hashmap {
	@Test
	public void POST() {
		
		HashMap map  = new HashMap();
		
		map.put("createdBy", "suma");
		map.put( "status", "Created");
		map.put("teamSize", 10);
		map.put("projectName", "project12");
		
		given().contentType(ContentType.JSON).body(map).
		when().post("http://49.249.29.6:8084/addProject").
		then().assertThat()
		.statusCode(201)
        .log().all();		
	}
	
	@Test
	public void delete() {
		given().delete("http://49.249.29.6:8084/projects/TY_PROJ_1780").then().assertThat().statusCode(204).log().all();
	}
}
