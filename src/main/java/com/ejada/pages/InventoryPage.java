package com.ejada.pages;

import com.ejada.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageTitle      = By.className("title");
    private By cartBadge      = By.className("shopping_cart_badge");
    private By cartIcon       = By.className("shopping_cart_link");

    public InventoryPage() {
        this.driver = DriverFactory.getDriver();
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle))
                       .getText().equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    public void addFirstProductToCart() {
        // Click the first "Add to cart" button
        By firstAddToCart = By.xpath("(//button[text()='Add to cart'])[1]");
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCart)).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public int getCartCount() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement badge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.className("shopping_cart_badge")
                )
            );

            String countText = badge.getText();
            System.out.println("Cart count: " + countText);

            return Integer.parseInt(countText);

        } catch (Exception e) {
            return 0; // no items in cart
        }
    
    }
}