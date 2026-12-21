package CRUD_operations_WithBDD;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

	public class DELETE {
		@Test
		public void Delete() {
			given()
			.delete("http://49.249.29.6:8084/projects/TY_PROJ_1662")
			.then()
			.assertThat().statusCode(204)
			.log()
			.all();
			
				
		}
}
