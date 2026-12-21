package Generate_Tokens;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

public class Oauth2_0 {
	
	@Test
	public void oauth() {
		Response resp = 
		given()
		.formParam("client_id","ninza-client")
		
		.formParam("client_secret","gPQBf1Yxew50MccMhzos1GeflyiSnXzM")
		
		.formParam("grant_type", "client_credentials")
		
		.when()

		.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		  resp.then().log().all();
		
		String oauth = resp.jsonPath().getString("access_token");
		System.out.println(oauth);
	}
}
