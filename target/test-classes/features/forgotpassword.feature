@forgotpassword

Feature: Forgot Password Module


  Scenario: Verify forgot password link navigation
    Given user is on login page
    When user clicks forgot password link
    Then reset password page should be displayed

  Scenario: Reset password with valid username
    Given user is on forgot password page
    When user enters valid username
    And clicks reset password button
    Then reset confirmation message should be displayed

  Scenario: Reset password with invalid username
    Given user is on forgot password page
    When user enters invalid username
    And clicks reset password button
    Then reset confirmation message should be displayed


  Scenario: Verify success message after reset
    Given user has submitted valid username for reset
    Then success message should be displayed
