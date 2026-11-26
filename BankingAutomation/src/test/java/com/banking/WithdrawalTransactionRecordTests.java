package com.banking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class WithdrawalTransactionRecordTests {

    @Test
    public void testWithdrawalTransactionRecord() {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        try {
            driver.manage().window().maximize();

            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
            );

            // Login as customer
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Customer Login')]")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")
            ));

            new org.openqa.selenium.support.ui.Select(
                    driver.findElement(By.id("userSelect"))
            ).selectByVisibleText("Harry Potter");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Login')]")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Account Number')]")
            ));

            // Deposit money first so the withdrawal can succeed
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Deposit')]")
            )).click();

            WebElement depositInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[placeholder='amount']")
                    )
            );

            depositInput.clear();
            depositInput.sendKeys("200");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@type='submit']")
            )).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Deposit Successful')]")
            ));

            // Open withdrawal form
wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//button[contains(.,'Withdrawl')]")
)).click();

// Wait for the withdrawal form to become active
wait.until(ExpectedConditions.textToBePresentInElementLocated(
        By.tagName("body"), "Amount to be Withdrawn"
));

WebElement withdrawalInput = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='amount']")
        )
);

withdrawalInput.clear();
withdrawalInput.sendKeys("50");

// Locate the submit button within the active withdrawal form
WebElement withdrawButton = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and contains(.,'Withdraw')]")
        )
);

withdrawButton.click();
// Print the resulting page state
try {
    Thread.sleep(2000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    throw new RuntimeException(e);
}

System.out.println("URL after withdrawal: " + driver.getCurrentUrl());
System.out.println("Page after withdrawal:");
System.out.println(driver.findElement(By.tagName("body")).getText());

            // Open transaction history
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Transactions')]")
            )).click();

            wait.until(ExpectedConditions.urlContains("listTx"));

            // Wait until the withdrawal record appears
            wait.until(driver1 -> {
                List<WebElement> rows = driver1.findElements(
                        By.xpath("//table//tbody/tr")
                );

                for (WebElement row : rows) {
                    String rowText = row.getText();

                    if (rowText.contains("50")
                            && rowText.contains("Debit")) {
                        return true;
                    }
                }

                return false;
            });

            List<WebElement> rows = driver.findElements(
                    By.xpath("//table//tbody/tr")
            );

            boolean withdrawalFound = false;

            System.out.println("========== TRANSACTION HISTORY ==========");

            for (WebElement row : rows) {
                String rowText = row.getText();
                System.out.println(rowText);

                if (rowText.contains("50")
                        && rowText.contains("Debit")) {
                    withdrawalFound = true;
                }
            }

            System.out.println("=========================================");

            Assert.assertTrue(
                    withdrawalFound,
                    "Withdrawal of 50 (Debit) was not recorded in transaction history."
            );

        } finally {
            driver.quit();
        }
    }
}
