@admin
Feature: Admin Module

Background:
	Given user is logged in
	
  Scenario: Verify Admin page access after login
    When user clicks Admin menu
    Then Admin page should be displayed

  Scenario: Search user by username
    And user is on Admin page
    When user searches user by username "Admin"
    Then user search results should be displayed

  Scenario: Add a new user with valid details
    Given user is on Admin page
    When user clicks add user button
    And user enters valid user details
    And user saves the user
    Then user should be added successfully

  Scenario: Edit existing user details
    Given user is on Admin page
    When user edits existing user details
    And user saves the changes
    Then user details should be updated

  Scenario: Delete an existing user
    Given user is on Admin page
    When user deletes an existing user
    Then user should be deleted successfully