Feature: Check Login Functionality
Scenario: User is able to log in with valid credentials
Given the user is on the login page
When the user enters valid username and password
Then the user should be redirected to the dashboard page
