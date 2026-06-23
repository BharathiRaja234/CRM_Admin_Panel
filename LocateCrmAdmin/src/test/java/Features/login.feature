Feature: To verify the functionality of login page

Background:
Given user launches the application
Scenario Outline: To verify the login with valid credential

And user enters the "<email>" in the email field
And user enters the "<password>" in the password field
When user clicks the login button 
Then user should be on dashboard

Examples:
|email|password|
|vaishnavibcabhc@gmail.com|Vaishu@123|



Scenario Outline: to verify login with invalid email
When user enters invalid mail "<email>"
And user enters the valid password "<password>"
When user clicked the login 
Then user should get email validation message 
 Examples:
 |email|password|
|vaishnavibcabhc@gmail|Vaishu@123|


Scenario Outline: to verify login with invalid password
When user enters email "<email>"
And user entered the invalid password "<password>"
When user clicked the login  button
Then user should get password validation message 
 Examples:
 |email|password|
|vaishnavibcabhc@gmail.com|Vaishu@|


Scenario Outline: to verify login with invalid credentials
When invalid email entered  "<email>"
And  invalid password entered "<password>"
When login clicked
Then validation message displayed 

Examples:
|email|password|
|vaishnavi|Vaish|



Scenario Outline: to verify empty fields validation 
When user leaves email empty "<email>" 
And user leaves password "<password>" empty 
When login button is clicked 
Then empty field validation mesage displayed

Examples:
|email|password|
| | |

@rememberme
Scenario Outline: to verify login with selecting checkbox
When user has entered email "<email>"
And user has entered password "<password>"
And user clicks the rememberme checkbox
Then user has clicked the login 

Examples:

|email|password|
|vaishnavibcabhc@gmail.com|Vaishu@123|












