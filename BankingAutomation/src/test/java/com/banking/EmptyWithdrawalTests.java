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

public class EmptyWithdrawalTests {

    @Test
    public void testEmptyWithdrawal() {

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

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Withdrawl']")))
                .click();

            WebElement amountInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")));

            amountInput.clear();

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")))
                .click();

            double finalBalance = Double.parseDouble(
                driver.findElement(balanceLocator).getText());

            Assert.assertEquals(
                finalBalance,
                initialBalance,
                0.001,
                "Balance changed after attempting an empty withdrawal.");

            System.out.println(
                "Empty withdrawal validation test passed.");

        } finally {
            driver.quit();
        }
    }
}

