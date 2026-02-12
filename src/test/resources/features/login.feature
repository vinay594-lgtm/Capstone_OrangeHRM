@login
Feature: Login Module

  Scenario: Login with valid username and password
    Given user is on login page
    When user enters valid username and valid password
    Then user should be navigated to dashboard

  Scenario: Login with invalid username
    Given user is on login page
    When user enters invalid username and valid password
    Then error message should be displayed

  Scenario: Login with invalid password
    Given user is on login page
    When user enters valid username and invalid password
    Then error message should be displayed

  Scenario: Login with blank credentials
    Given user is on login page
    When user clicks login button without entering credentials
    Then validation message should be displayed

  Scenario: Verify all UI elements on Login page
    Given user is on login page
    Then username field should be visible
    And password field should be visible
    And login button should be visible
    And forgot password link should be visible

  Scenario: Verify error message for invalid login
    Given user is on login page
    When user enters invalid credentials
    Then proper error message should be shown
