Feature: Get a random cat fact

Scenario: Get a cat fact from CatFacts API
	Given the CatFacts API is available
	When I send a GET request to /fact
	Then the response status should be 200
	And the fact should not be empty
	 