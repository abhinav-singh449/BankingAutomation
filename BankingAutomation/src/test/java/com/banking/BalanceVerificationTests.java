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

public class BalanceVerificationTests {


@Test
public void verifyBalanceAfterDepositAndWithdrawal() {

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

        // Deposit 100
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Deposit']")
        )).click();

        WebElement depositInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form//input[@type='number']")
            )
        );

        depositInput.sendKeys("100");

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//form//button[normalize-space(.)='Deposit']")
        )).click();

        // Wait for deposit balance update
        wait.until(d -> {
            String balance = driver.findElement(balanceLocator).getText();
            return !balance.isEmpty()
                && Double.parseDouble(balance) == initialBalance + 100;
        });

        double balanceAfterDeposit = Double.parseDouble(
            driver.findElement(balanceLocator).getText()
        );

        Assert.assertEquals(
            balanceAfterDeposit,
            initialBalance + 100,
            0.001,
            "Balance did not update correctly after deposit."
        );

        // Withdraw 50
        // Withdraw 50
wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//button[normalize-space(.)='Withdrawl']")
)).click();

// Wait for the withdrawal form to become visible
WebElement withdrawalInput = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//form[.//button[normalize-space(.)='Withdraw']]//input[@type='number']")
    )
);

withdrawalInput.clear();
withdrawalInput.sendKeys("50");

WebElement withdrawalButton = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Withdraw']")
    )
);

withdrawalButton.click();

// Wait until the balance reflects the withdrawal
wait.until(d ->
    Double.parseDouble(
        d.findElement(balanceLocator).getText()
    ) == initialBalance + 50
);

double finalBalance = Double.parseDouble(
    driver.findElement(balanceLocator).getText()
);

Assert.assertEquals(
    finalBalance,
    initialBalance + 50,
    0.001,
    "Balance did not update correctly after withdrawal."
);

System.out.println("Initial Balance: " + initialBalance);
System.out.println("After Deposit: " + balanceAfterDeposit);
System.out.println("After Withdrawal: " + finalBalance);
System.out.println(
    "Balance verification after deposit and withdrawal passed."
);
    } finally {
        driver.quit();
    }
}


}
