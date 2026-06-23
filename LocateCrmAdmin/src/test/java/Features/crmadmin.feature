@test
Feature: To verify the functionality of CRM admin panel

Scenario Outline: To verify the functionality of login page
 Given user launched the application 
 When user enters the email in "<email>"
 And user enters the password in "<password>"
 When   user clicks login 
 Then  user should be navigated to dashboard "<expected result>"
 
 Examples:
|email|password|expected result|
#|vaishnavibcabhc@gmail.com|Vaishu@123|pass|
#|vaishnavibcabhc@gmail|Vaishu@123|fail|
#|vaishnavibcabhc.com|Vaishu@123|fail|
#|vaishnvaibcabchc|Vaishu|fail|
#| |Vaishu@123|fail|
#|vaishnavibcabhc@gmail.com| |fail|
#| | |fail|
|vaishnavibcabhc@gmail.com|Vaishu@123|pass|


Scenario Outline: : To verify the functionality of deals


When user clicks deals on the dashboard 
And user validates total pipeline card
And user clicks add deal button 
Then user should see add new deal page
And user clicks cancel button
When user clicked add deal button
Then user selects customer category
And user enters "<deal name>" in deal name
And user enters "<deal value>" in deal value
Then user selected stage 
And user enters the "<probability>" in probaility 
Then user gives "<expected close date>"
And user enters the "<notes>" in notes 
When  user clicks add button 
Then deal shoul be saved and redirected to dashboard

Examples:
|deal name|deal value|probability|expected close date|notes|
|Industries|50000|50|06242026|prime business started|
|133|abc|ab| |123|
| | | | | |


Scenario Outline: to verify the search bar functionality

When user enters deal name in "<search>" and search the business 
Then relevant details should be displayed 


Examples:
|search|
|Prime Industries|


Scenario Outline: to verify that user can edit the created deal
 When user clicks the edit button 
 Then edit page should be displayed 
 And user enters "<deal name>" in deal name field 
 Then user entered "<deal value>" in deal value field 
 When user clicked the add 
  Examples:
|deal name| deal value|
|Factory|500|














