

Feature: Login Check in MT WebSite

Scenario: Login Check
Given open the chrome browser
And pass the correct url
When user pass the correct credentials as username "<uname>" and password "<pass>"
	
And user click on submit button
Then login success page display
And user able to flight booking

Examples:
|uname|pass|
	|QQQQ|qqqq|