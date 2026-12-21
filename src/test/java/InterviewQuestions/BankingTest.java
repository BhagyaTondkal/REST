package InterviewQuestions;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BankingTest{
	public static void main(String[] args) {
		Response res = RestAssured
				.given()
				.when()
				.get("https://api.example.com/bank/details");
		
		String address = res.jsonPath().getString("address");
		String state = res.jsonPath().getString("state");
		
		System.out.println(address);
		System.out.println(state);
		
		if(address.contains(state)){
			System.out.println("passed");
		}
		else {
			System.out.println("failed");
		}
				
	}
}