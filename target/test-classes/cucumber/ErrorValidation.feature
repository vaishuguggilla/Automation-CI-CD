@tag
Feature: Error validation
 
Background:
Given I landed on ecomerce page



@ErrorValidation
Scenario Outline: login error validation
Given I landed on ecomerce page
When  Logged in with username <name> and password <password>
Then "Incorrect email or password." message is displayed 
Examples:
		|name                  |password     |
		|guggilla15@gmail.com  |Vaishu@12    |

