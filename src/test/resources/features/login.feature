Feature: SauceDemo Login Validation

  Scenario: UC-1 Empty credentials
    Given I am on the login page
    When I type username "asdf"
    And I type password "pass"
    And I clear both fields
    And I click Login
    Then I should see error "Username is required"

  Scenario: UC-2 Missing password
    Given I am on the login page
    When I type username "standard_user"
    And I clear the password field
    And I click Login
    Then I should see error "Password is required"

  Scenario: UC-3 Valid credentials
    Given I am on the login page
    When I type username "standard_user"
    And I type password "secret_sauce"
    And I click Login
    Then I should be on the products page