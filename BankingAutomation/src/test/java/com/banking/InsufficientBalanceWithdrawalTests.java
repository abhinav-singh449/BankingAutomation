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

public class InsufficientBalanceWithdrawalTests {

    @Test
    public void verifyWithdrawalWithInsufficientBalance() {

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

            // Read initial balance
            By balanceLocator = By.xpath(
                "//div[contains(@class,'center')]/strong[2]"
            );

            double initialBalance = Double.parseDouble(
                wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                        balanceLocator
                    )
                ).getText()
            );

            // Open withdrawal section
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Withdrawl']")
            )).click();

            WebElement withdrawalInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")
                )
            );

            // Attempt to withdraw more than the available balance
            withdrawalInput.clear();
            withdrawalInput.sendKeys(
                String.valueOf((long) initialBalance + 1000)
            );

            WebElement withdrawalButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")
                )
            );

            withdrawalButton.click();

            // Verify that the application displays a rejection message
            WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Transaction Failed')]")
                )
            );

            Assert.assertTrue(
                message.isDisplayed(),
                "Expected the application to reject the withdrawal."
            );

            // Verify that the balance remains unchanged
            double finalBalance = Double.parseDouble(
                wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                        balanceLocator
                    )
                ).getText()
            );

            Assert.assertEquals(
                finalBalance,
                initialBalance,
                0.001,
                "Balance changed after an insufficient-balance withdrawal."
            );

            System.out.println("Initial balance: " + initialBalance);
            System.out.println("Final balance: " + finalBalance);
            System.out.println(
                "Insufficient-balance withdrawal test passed."
            );

        } finally {
            driver.quit();
        }
    }
}

