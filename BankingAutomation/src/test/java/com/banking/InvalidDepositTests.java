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

public class InvalidDepositTests {

@Test
public void verifyZeroDepositDoesNotIncreaseBalance() {

    WebDriver driver = new ChromeDriver();

    try {
        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        driver.get(
            "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
        );

        // Login as Harry Potter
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

        // Open Deposit section
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Deposit']")
        )).click();

        // Enter zero as the deposit amount
        WebElement depositInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form//input[@type='number']")
            )
        );

        depositInput.clear();
        depositInput.sendKeys("0");

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//form//button[normalize-space(.)='Deposit']")
        )).click();

        // Wait briefly for the application to process the deposit
        Thread.sleep(1000);

        double finalBalance = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        System.out.println("Initial balance: " + initialBalance);
        System.out.println("Balance after zero deposit: " + finalBalance);

        // Verify that the balance did not increase
        Assert.assertEquals(
            finalBalance,
            initialBalance,
            0.001,
            "Balance changed after attempting a zero deposit."
        );

        System.out.println("Zero deposit did not increase the balance.");

    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        Assert.fail("Test interrupted.", e);
    } finally {
        driver.quit();
    }
}

}
