package com.banking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CustomerLogoutTests {

    @Test
    public void testCustomerLogout() {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Open the banking application.
            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
            );

            // Click Customer Login.
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")
            )).click();

            // Select Harry Potter.
            new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")
                )
            )).selectByVisibleText("Harry Potter");

            // Click the Login button.
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Login']")
            )).click();

            // Verify that the customer dashboard is displayed.
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[normalize-space(.)='Deposit']")
            ));

            System.out.println("Customer login successful.");

            // Click Logout.
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Logout']")
            )).click();

            // Wait for the customer selection page to appear.
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("userSelect")
            ));

            // Verify that logout returned to the customer selection page.
            Assert.assertTrue(
                driver.getCurrentUrl().contains("#/customer"),
                "Logout failed: the application did not return to the customer selection page. Current URL: "
                    + driver.getCurrentUrl()
            );

            Assert.assertTrue(
                driver.findElement(By.id("userSelect")).isDisplayed(),
                "Customer selection dropdown is not displayed after logout."
            );

            System.out.println("Customer logout test passed.");

        } finally {
            driver.quit();
        }
    }
}