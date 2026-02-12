@myinfo
Feature: My Info Module

Background:
	Given user is logged in
  Scenario: Verify My Info page access
    When user clicks My Info menu
    Then My Info page should be displayed

  Scenario: Update personal details
    Given user is on My Info page
    When user updates personal details
    And saves personal details
    Then personal details should be updated

  Scenario: Update contact details
    Given user is on My Info page
    When user updates contact details
    And saves contact details

  Scenario: Save and verify updated information
    Given user has updated profile information
    Then updated information should be saved successfully