package BASE_API;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class Base_API_Class {

	public static RequestSpecification r ;
	 public void setup() {
	RestAssured.baseURI = "http://49.249.29.6:8084";
	
	r = RestAssured.given().header("content-type","application/json")
			.header("accept","application/json");
	
	 }
	}
	
	
	
	

