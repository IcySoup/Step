Feature: Login functionality test
  @Run @UI
  Scenario: Positive login testing
    Given login insert username
    And user insert password
    When user clicks on Login button
    Then user is redirected to homepage
    And user clicks on LogOut button
    And insert username
    And insert password