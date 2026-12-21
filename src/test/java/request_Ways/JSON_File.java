package request_Ways;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

public class JSON_File {
	
	@Test
	public void file() {
		
		File file = new File("C:\\Users\\manik\\eclipse-workspace\\RestAssured_project\\src\\main\\resources\\ninzaHRM.json");
	
		given().contentType(ContentType.JSON).body(file)
		.when().post("http://49.249.29.6:8084/addProject")
		.then().assertThat().statusCode(201).log().all();		
	}
	
	@Test
	public void delete() {
		given()
		.delete("http://49.249.29.6:8084/projects/TY_PROJ_1667").then().assertThat().statusCode(204).log().all();		
}
}