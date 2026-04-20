@ui @login
Feature: Sauce Demo Login

  Background:
    Given I open the login page

  @valid
  Scenario: Successful login with valid credentials
    When I login with username "standard_user" and password "secret_sauce"
    Then I should see the products page

  @invalid
  Scenario: Login with invalid credentials
    When I login with username "invalid_user" and password "wrong_pass"
    Then I should see an error message "Epic sadface: Username and password do not match any user in this service"

  @locked
  Scenario: Locked out user cannot login
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see an error message "Epic sadface: Sorry, this user has been locked out."

  @empty
  Scenario: Login with empty credentials
    When I login with username "" and password ""
    Then I should see an error message "Epic sadface: Username is required"

  @emptypassword
  Scenario: Login with missing password
    When I login with username "standard_user" and password ""
    Then I should see an error message "Epic sadface: Password is required"