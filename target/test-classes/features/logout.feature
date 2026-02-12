@logout
Feature: Logout Module

  Background:
    Given user is logged in

  Scenario: Verify logout functionality
    When user clicks logout option
    Then login page should be displayed

  Scenario: Verify session termination after logout
    When user click logout option
    And user tries to access application URL
    Then user should be redirected to login page