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

public class TransactionResetTests {

    @Test
    public void verifyTransactionResetButton() {

        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
            );

            // Customer login
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")
            )).click();

            WebElement customerDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")
                )
            );

            new Select(customerDropdown)
                .selectByVisibleText("Harry Potter");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Login']")
            )).click();

            // Create a transaction so the history is not empty
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Deposit']")
            )).click();

            WebElement depositInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form//input[@type='number']")
                )
            );

            depositInput.clear();
            depositInput.sendKeys("100");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form//button[normalize-space(.)='Deposit']")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Deposit Successful')]")
            ));

            // Open transaction history
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Transactions']")
            )).click();

            // Wait for the transaction table
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table")
            ));

            // Look for a reset button
            Assert.assertTrue(
                driver.findElements(
                    By.xpath("//button[normalize-space(.)='Reset']")
                ).size() > 0,
                "Reset button was not found on the transaction history page."
            );

            WebElement resetButton = driver.findElement(
                By.xpath("//button[normalize-space(.)='Reset']")
            );

            Assert.assertTrue(
                resetButton.isDisplayed(),
                "Reset button is not visible."
            );

            System.out.println(
                "Transaction history reset button is available."
            );

        } finally {
            driver.quit();
        }
    }
}

