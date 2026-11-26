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

public class InvalidWithdrawalTests {


@Test
public void verifyWithdrawalAboveBalanceIsRejected() {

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

        By balanceLocator = By.xpath(
            "//div[contains(@class,'center')]/strong[2]"
        );

        // Record initial balance
        double initialBalance = Double.parseDouble(
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    balanceLocator
                )
            ).getText()
        );

        // Deposit 100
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

        // Verify deposit
        wait.until(d ->
            Double.parseDouble(
                d.findElement(balanceLocator).getText()
            ) == initialBalance + 100
        );

        double balanceBeforeWithdrawal = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        // Open withdrawal section
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Withdrawl']")
        )).click();

        WebElement withdrawInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")
            )
        );

        withdrawInput.clear();
        withdrawInput.sendKeys("150");

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")
        )).click();

        // Verify that the balance remains unchanged
        Thread.sleep(1000);

        double finalBalance = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        Assert.assertEquals(
            finalBalance,
            balanceBeforeWithdrawal,
            0.001,
            "Balance changed after an invalid withdrawal."
        );

        // Verify rejection message
        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Transaction Failed')]")
            )
        );

        Assert.assertTrue(
            message.getText().contains("Transaction Failed"),
            "Expected an invalid withdrawal rejection message."
        );

        System.out.println(
            "Invalid withdrawal rejected. Balance remains: " + finalBalance
        );

    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        Assert.fail("Test interrupted.", e);
    } finally {
        driver.quit();
    }
}


}
