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

public class WithdrawalTests {

@Test
public void verifyWithdrawalUpdatesBalance() {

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

        // Read initial balance
        double initialBalance = Double.parseDouble(
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    balanceLocator
                )
            ).getText()
        );

        System.out.println("Initial balance: " + initialBalance);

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

        // Wait until the deposit is reflected in the balance
        wait.until(d ->
            Double.parseDouble(
                d.findElement(balanceLocator).getText()
            ) == initialBalance + 100
        );

        double balanceAfterDeposit = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        Assert.assertEquals(
            balanceAfterDeposit,
            initialBalance + 100,
            0.001,
            "Deposit did not update the balance correctly."
        );

        System.out.println(
            "Balance after deposit: " + balanceAfterDeposit
        );

        // Open withdrawal section

        // Open withdrawal section
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Withdrawl']")
        )).click();

        // Wait for the withdrawal form to become visible
        WebElement withdrawInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")
            )
        );

        withdrawInput.clear();
        withdrawInput.sendKeys("50");

        WebElement withdrawButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")
            )
        );

        withdrawButton.click();

// Wait briefly for the balance to update
wait.until(d ->
    Double.parseDouble(
        d.findElement(balanceLocator).getText()
    ) == initialBalance + 50
);

        String balanceText = driver.findElement(balanceLocator).getText();
        System.out.println("Balance after withdrawal attempt: " + balanceText);

        Assert.assertEquals(
            Double.parseDouble(balanceText),
            initialBalance + 50,
            0.001,
            "Expected balance to decrease from 100 to 50 after withdrawal."
        );


        double finalBalance = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        Assert.assertEquals(
            finalBalance,
            initialBalance + 50,
            0.001,
            "Balance did not decrease correctly after withdrawal."
        );

        System.out.println("Withdrawal amount: 50");
        System.out.println("Final balance: " + finalBalance);

    } finally {
        driver.quit();
    }
}

}
