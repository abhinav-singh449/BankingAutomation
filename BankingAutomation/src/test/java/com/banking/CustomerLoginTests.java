package com.banking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CustomerLoginTests {


@Test
public void verifyCustomerCanLogin() {

    WebDriver driver = new ChromeDriver();

    try {
        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        driver.get(
            "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
        );

        // Click the exact Customer Login button
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")
            )
        ).click();

        // Wait for the customer dropdown
        WebElement customerDropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("select#userSelect")
            )
        );

        // Select Harry Potter
        Select select = new Select(customerDropdown);
        select.selectByVisibleText("Harry Potter");

        // Click the exact Login button
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Login']")
            )
        ).click();

        // Verify the dashboard
        WebElement depositButton = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[normalize-space(.)='Deposit']")
            )
        );

        Assert.assertTrue(
            depositButton.isDisplayed(),
            "Customer dashboard did not open."
        );

        System.out.println("Customer login successful.");
        System.out.println("Customer: Harry Potter");
        System.out.println("Customer dashboard: Visible");

    } finally {
        driver.quit();
    }
}


}
