@pim
Feature: PIM Module Management

  Background:
    Given user is logged in to the application
    And user navigates to the PIM module

  Scenario: Add a new employee 
    When user enters "Jonny" and "Lee" as employee details
    And saves the new employee
    Then a success message "Successfully Saved" should be displayed

  Scenario: Search employee by ID 
    When user searches for employee ID "0396"
    Then the employee record for "Jonny Lee" should appear in the results table

  Scenario: Edit employee details 
    Given user has searched and opened the details for ID "0396"
    When user updates the middle name to "Middleton"
    And clicks on save
    Then the personal details should be updated successfully

  Scenario: Upload employee profile picture 
    Given user is on the edit details page for employee "0396"
    When user selects a valid image file for the profile picture
    Then the profile picture should be updated on the dashboard
    
  Scenario: Delete employee record 
    When user deletes the first employee record
    Then the record should no longer be visible in the PIM table