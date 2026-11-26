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

public class DepositTests {


@Test
public void verifyDepositUpdatesBalance() {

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
        WebElement balanceElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'center')]/strong[2]")
            )
        );

        double initialBalance = Double.parseDouble(
            balanceElement.getText()
        );

        // Open Deposit section
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Deposit']")
        )).click();

        // Enter deposit amount
WebElement amountInput = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@type='number']")
    )
);

amountInput.clear();
amountInput.sendKeys("100");

// Click the Deposit button inside the active form
WebElement submitDeposit = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//form//button[normalize-space(.)='Deposit']")
    )
);

submitDeposit.click();

        // Verify updated balance
        wait.until(d ->
    Double.parseDouble(
        d.findElement(
            By.xpath("//div[contains(@class,'center')]/strong[2]")
        ).getText()
    ) == initialBalance + 100
);

        double updatedBalance = Double.parseDouble(
            driver.findElement(
                By.xpath("//div[contains(@class,'center')]/strong[2]")
            ).getText()
        );

        Assert.assertEquals(
            updatedBalance,
            initialBalance + 100,
            0.001,
            "Balance did not increase by 100 after deposit."
        );

        System.out.println("Initial balance: " + initialBalance);
        System.out.println("Deposit amount: 100");
        System.out.println("Updated balance: " + updatedBalance);

    } finally {
        driver.quit();
    }
}


}
