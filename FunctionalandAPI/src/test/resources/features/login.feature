Feature: Hybrid Login Test

  Scenario: Validate login via UI and API
    Given user is on login page
    When user enters valid credentials
    Then user should be on dashboard
    And user hits login API
    Then API should return token