@tag
Feature: Purchase the order from Ecommerce website
 
Background:
Given I landed on ecomerce page


@Regression
Scenario Outline: Positive Test of Submitting the order
Given Logged in with username <name> and password <password>
When Add product <productname> to cart
And checkout <productname> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
Examples:
		|name                  |password     |productname    |
		|guggilla15@gmail.com  |Vaishu@123   |IPHONE 13 PRO  |

