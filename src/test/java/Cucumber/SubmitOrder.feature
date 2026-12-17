@tag
Feature: Purchase the order from the econnerce Website

	Background:
	Given I landed the Ecommerce Page
	
	@Regression
	Scenario Outline: Positive test of Submitting the order
	    Given Logged in with username <name> and password <password>
	    When I add product <productName> to cart
	    And Checkout <productName> and submit order
	    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
	    
	    Examples:
			| name					| password		| productName		|
			| rahul121@gmail.com	| Rahuldey@1	| ZARA COAT 3		|
	    