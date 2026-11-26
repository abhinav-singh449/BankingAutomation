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

public class WithdrawalBalanceVerificationTests {

    @Test
    public void testWithdrawalReducesBalanceCorrectly() {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        try {
            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")))
                .click();

            WebElement customerDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")));

            new Select(customerDropdown)
                .selectByVisibleText("Harry Potter");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Login']")))
                .click();

            By balanceLocator = By.xpath(
                "//div[contains(@class,'center')]/strong[2]");

            double initialBalance = Double.parseDouble(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    balanceLocator)).getText());

            // Deposit first to ensure sufficient funds.
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Deposit']")))
                .click();

            WebElement depositInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form[.//button[normalize-space(.)='Deposit']]//input[@type='number']")));

            depositInput.clear();
            depositInput.sendKeys("300");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Deposit']")))
                .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Deposit Successful')]")));

            double balanceAfterDeposit = Double.parseDouble(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    balanceLocator)).getText());

            Assert.assertEquals(
                balanceAfterDeposit,
                initialBalance + 300,
                0.001,
                "Balance did not increase correctly after deposit.");

            // Withdraw 100.
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Withdrawl']")))
                .click();

            WebElement withdrawInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")));

            withdrawInput.clear();
            withdrawInput.sendKeys("100");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")))
                .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Transaction successful')]")));

            wait.until(driver1 ->
                Double.parseDouble(
                    driver1.findElement(balanceLocator).getText())
                    == balanceAfterDeposit - 100
            );

            double finalBalance = Double.parseDouble(
                driver.findElement(balanceLocator).getText());

            Assert.assertEquals(
                finalBalance,
                initialBalance + 200,
                0.001,
                "Balance was not reduced by the withdrawal amount.");

            System.out.println(
                "Withdrawal balance verification passed.");

        } finally {
            driver.quit();
        }
    }
}
