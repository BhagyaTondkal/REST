package CRUD_operations_WithBDD;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GET {

		@Test
		public void Get() {
			given().get("http://49.249.29.6:8084/projects")
			.then()
			.assertThat()
			.statusCode(200)
			.log()
			.all();
		}
}
