Feature: To test the customer login for Sauselabs
  Scenario: Login using valid credentials

    Given user is navigating to login page
    When user enters username and password
    And click on login button
    #+Then verify display homepage
