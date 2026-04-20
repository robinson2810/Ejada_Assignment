package com.ejada.stepdefs;

import com.ejada.pages.LoginPage;
import com.ejada.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;

    @Before
    public void setUp() {
        DriverFactory.initDriver();
        loginPage = new LoginPage();
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Given("I open the login page")
    public void iOpenTheLoginPage() {
        loginPage.open();
    }

    @When("I login with username {string} and password {string}")
    public void iLoginWith(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeErrorMessage(String expectedMsg) {
        Assert.assertTrue(loginPage.isErrorDisplayed(),
            "Error message not displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMsg);
    }
}