Feature: My Title of this feature
Background: launching driver

@regressiontest
Scenario: login to the application
Given : this is valid

@endtoend
Scenario: search doc
Given : this is valid doc

@regressiontest
Scenario: search contact
Given : this is valid contact

Scenario: search task
Given : this is valid task

@regressiontest @endtoend
Scenario: search call
Given : this is valid call

@endtoend @SmokeTest
Scenario: search email
Given : this is valid email

@endtoend
Scenario: search documents all
Given : this is valid all documents

@regressiontest @endtoend
Scenario: search forms
Given : this is valid froms

@SmokeTest
Scenario: search report 
Given : this is valid report

@SmokeTest
Scenario: application logout
Given : this is valid logout



