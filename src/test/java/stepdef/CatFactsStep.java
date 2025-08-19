package stepdef;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CatFactsStep {
	
	private Response response;
	
	@Given("the CatFacts API is available")
	public void the_catfacts_api_is_available() {
		//Send request  GET to endpoint /fact
		response = get("https://catfact.ninja/fact");
		assertThat(response.getStatusCode(), is(200));
	}
	
	@When("I send a GET request to \\/fact")
	public void i_send_a_get_request_to_fact() {
		response = get("https://catfact.ninja/fact");
	}
	
	@Then("the response status should be {int}")
	public void the_response_status_should_be(Integer StatusCode) {
		//Verify the status code is the expected
		assertThat(response.getStatusCode(), is(StatusCode));
	}
	
	@Then("the fact should not be empty")
	public void the_fact_should_not_be_empty() {
		//Extract fact from json and verify is not empty
		String fact = response.jsonPath().getString("fact");
		System.out.println("Cat fact: " + fact);
		assertThat(fact, is(not(emptyOrNullString())));
	}
}
