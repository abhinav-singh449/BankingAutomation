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

public class CustomerAccountDetailsTests {

    @Test
    public void verifyCustomerAccountDetails() {

        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
            );

            // Open customer login
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")
            )).click();

            // Select Harry Potter
            WebElement customerDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")
                )
            );

            new Select(customerDropdown)
                .selectByVisibleText("Harry Potter");

            // Log in
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Login']")
            )).click();

            // Verify customer name
            // Verify customer dashboard
WebElement depositButton = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//button[normalize-space(.)='Deposit']")
    )
);

Assert.assertTrue(
    depositButton.isDisplayed(),
    "Customer dashboard did not open."
);

System.out.println("Customer login successful: Harry Potter");

            // Verify account number information is displayed
            WebElement accountNumber = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Account Number')]")
                )
            );

            Assert.assertTrue(
                accountNumber.isDisplayed(),
                "Account number information is not displayed."
            );

            // Verify balance information is displayed
            WebElement balance = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'center')]/strong[2]")
                )
            );

            Assert.assertFalse(
                balance.getText().trim().isEmpty(),
                "Account balance is empty."
            );

System.out.println("Customer: Harry Potter");
            System.out.println("Account details displayed successfully.");

        } finally {
            driver.quit();
        }
    }
}


