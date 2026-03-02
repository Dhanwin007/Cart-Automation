package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class App {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/products");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("search_product")).sendKeys("Men Tshirt");
        driver.findElement(By.id("submit_search")).click();

        // 🔹 Hover over product (required!)
        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("a[data-product-id='2']")
                )
        );

        Actions actions = new Actions(driver);
        actions.moveToElement(product).perform();

        // 🔹 Click Add to Cart using same ID
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-product-id='2']")
        )).click();

        // 🔹 Wait for modal and click View Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#cartModal a[href='/view_cart']")
        )).click();

        System.out.println("Navigated to Cart page successfully");
    }
}
