@tag
Feature: Error validation
	
	@ErrorValidation
	Scenario Outline:
		Given I landed the Ecommerce Page
		When Logged in with username <name> and password <password>
		Then "Incorrect email or password." message is displayed
		
		Examples:
			| name					| password		|
			| rahul121@gmail.com	| Rahuldey@		|

