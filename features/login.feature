
@valid
Feature: Orange HRM application
Background: user in the login page

Given user enter the valid details
When user enter the email "Admin" and password "admin123"
Then enter into the home page

Given user enter the invalid details
When user enter the wrong email "aaa" and password "123"
Then display the error message
