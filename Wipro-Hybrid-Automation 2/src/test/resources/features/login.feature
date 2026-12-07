Feature: Demo shopping website login

  Scenario: User logs in with a valid demo account
    Given the user opens the demo shopping website
    When the user logs in with valid demo credentials
    Then the products page should be displayed
