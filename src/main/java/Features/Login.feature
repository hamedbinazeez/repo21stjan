#Author: hamedbinaziz@gmail.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
#@tag
Feature: Free CRM Login Feature with Hooks
  #I want to use this template for my feature file

 #@tag1
  #Background: user able to launch chrome
   #Given user is already on Login Page
#
  @RegressionTest
  Scenario: Free CRM Login Test Scenario
    Given user is already on Login Page
    When title of login page is Free CRM
    Then user entering "mohdhamed" and "test@123"
    Then user clicks on login button
    Then user is on home page
    And user closes the browser
    
       
#@SmokeTest   
   #Scenario: Free CRM data points   
   #When title of login page is Free CRM
   #Then user enters UserName as un and Password as pw
   #Then user clicks on login button
   #Then user is on home page
   #And user closes the browser
   
   
   
   
 #@RegressionTest1
  #Scenario Outline: Free CRM data points   
   #Given user is already on Login Page
   #When title of login page is Free CRM
   #Then user enters UserName as "<usernames>" and Password as "<passwords>"
   #Then user clicks on login button
   #Then user is on home page
   #Then user clicks on new contact
   #Then user enter details of new contacts "<First Name>" and "<Last name>"
   #And user saves the contact
   #And user closes the browser
    #  Examples: 
    #  | usernames  | passwords |First Name | Last name |
     # | mohdhamed | test@123 | mujahed | bhai |
   
    