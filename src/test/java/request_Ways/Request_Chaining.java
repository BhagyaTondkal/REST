package request_Ways;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Request_Chaining {
	String baseURI = "http://49.249.29.6:8084";
    String projectId;
    
	@Test
	public void Post() {
		JSONObject json = new JSONObject();
        json.put("projectName", "SeleniumProject5");
        json.put("createdBy", "suma");
        json.put("status", "Created");
        json.put("teamSize", 10);
             
        Response resp = given().baseUri(baseURI).contentType(ContentType.JSON).body(json.toString())
        		.when().post("/addProject")
        		.then().statusCode(201).extract().response(); 
        projectId= resp.jsonPath().getString("projectId");
        System.out.println("created project id : " + projectId);          
	}
	
	@Test(dependsOnMethods = "Post" )
    public void get() {
		JSONObject json = new JSONObject();
  	  given().baseUri(baseURI).pathParam("projectId", projectId)
  	  .when().get("/projects/{projectId}")
  	  .then().log().all();   
    }
		
	@Test(dependsOnMethods = "get")
	public void deleteProject() {
		 given()
         .baseUri(baseURI)
         .pathParam("projectId", projectId)
     .when()
         .delete("/projects/{projectId}")
     .then()
         .statusCode(204);

     System.out.println("Project deleted successfully");
 }
	
}