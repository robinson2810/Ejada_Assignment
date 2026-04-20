@ui @order
Feature: Product Order Flow

  Background:
    Given I open the login page
    And I login with username "standard_user" and password "secret_sauce"
    And I should see the products page

  @checkout
  Scenario: Add product to cart and complete checkout
    When I add the first product to the cart
    Then the cart count should be 1
    When I go to the cart
    Then the cart should have items
    When I click checkout
    And I fill checkout details "John" "Doe" "12345"
    And I click continue
    And I click finish
    Then I should see the order confirmation "Thank you for your order!"