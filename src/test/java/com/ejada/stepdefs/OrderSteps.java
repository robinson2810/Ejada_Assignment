package com.ejada.stepdefs;

import com.ejada.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class OrderSteps {

    private InventoryPage inventoryPage = new InventoryPage();
    private CartPage      cartPage      = new CartPage();
    private CheckoutPage  checkoutPage  = new CheckoutPage();

    @Then("I should see the products page")
    public void iShouldSeeProductsPage() {
        Assert.assertTrue(inventoryPage.isLoaded(),
            "Products page not loaded");
    }

    @When("I add the first product to the cart")
    public void iAddFirstProductToCart() {
        inventoryPage.addFirstProductToCart();
    }

    @Then("the cart count should be {int}")
    public void theCartCountShouldBe(int expected) {
        Assert.assertEquals(inventoryPage.getCartCount(), expected);
    }

    @When("I go to the cart")
    public void iGoToTheCart() {
        inventoryPage.goToCart();
    }

    @Then("the cart should have items")
    public void theCartShouldHaveItems() {
        Assert.assertTrue(cartPage.hasItems(), "Cart is empty");
    }

    @When("I click checkout")
    public void iClickCheckout() {
        cartPage.clickCheckout();
    }

    @When("I fill checkout details {string} {string} {string}")
    public void iFillCheckoutDetails(String first, String last, String zip) {
        checkoutPage.fillDetails(first, last, zip);
    }

    @When("I click continue")
    public void iClickContinue() {
        checkoutPage.clickContinue();
    }

    @When("I click finish")
    public void iClickFinish() {
        checkoutPage.clickFinish();
    }

    @Then("I should see the order confirmation {string}")
    public void iShouldSeeOrderConfirmation(String expected) {
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), expected);
    }
}