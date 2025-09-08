Feature: Open MRS Medical Application Testing

  Scenario: Login Page
    Given User launch the Browser
    When User launch the URL
    And User enters username  
    And User enter password 
    And  User Select any one location
    And click on Login button
    Then validate that dashboard page "Logged in as Super User (admin) at Inpatient Ward."
    
  Scenario: Registration Page  
    Given User click on Register
    And User enters personal details name  
     And User enter familyname 
    And click next button
    When User select gender
    And click next button
    When User enter date 
    And User enter year 
    And User select month
    And click next button
    When User enters address1 
    And User enters address2 
    And User enter city 
    And User enter state 
    And User enter country 
    And click next button
    When User enters phone number 
    And click next button
    When User select the relationship
    And User enter the relative name 
    And click next button
    Then Verify the personal details 
    And click confirm button
   
  Scenario: Start visit Page 
    Given User must click on Start Visit
		When User must click confirm
		And User must click Attachment
		And User should click dropzone
		And User must enter the caption
		And click upload button
		Then User must validate the successfull message

Scenario: File Attachment and Adding Capture Vital		
		Given User Redirected to Person detail Page
	  Then Verify attachement section has attached
    Then Verify recent visit entry on current date and attachement Tag
    And User must click on End Visit action
    And User must again  start visit action 
    And User Click on Capture vitals menu
    And User Must enter Height and Weight 
    Then Verify Displayed BMI based on given Height and Weight
    And User must click Save form to Save
    And Click on End Visit

Scenario: Merge Visit
    Given User must redirected to Patient Detail Page
    Then Verify given Height and Weight is displayed correctly
    Then Verify Recent Visit has one more Entry for current date with Vitals Tag
    And User must click on Merge Visit
    And User must select Vital and Attachment to merge
    And User must click Merge Selected Visit
    And User must click Return button to Redirected to Patient details
    Then Verify Recent visit has one entry with merged visits.
    And User must click on Add Past Visit
    Then Verify Future Date is Not Clickable
    And User must click cancel
    Then User Redirected to Patient Details
    
 Scenario: Delete Patient details   
    Given User must click Delete button
    When User should Provide Reason to delete the Patient Details
    And User must click on confirm button
    Then Verify the Toaster Message
    Then Verify the deleted patient should not listed out in the table using search options
    
    

		