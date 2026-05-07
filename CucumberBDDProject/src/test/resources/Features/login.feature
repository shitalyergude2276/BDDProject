Feature: Login functionality validation
Scenario Outline: Login with valid credentials
Given User is on the login page
When User enter the valid "<username>" and "<password>"
And Clicks on login button
Then User should be able to login and should navigate to home page

Examples:

| username | password | 

| standard_user | secret_sauce |
| problem_user | secret_sauce |
| performance_glitch_user | secret_sauce |