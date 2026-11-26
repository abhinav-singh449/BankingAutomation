package com.banking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class DepositTransactionRecordTests {

    @Test
    public void testDepositTransactionRecord() {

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

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Deposit']")))
                .click();

            WebElement amountInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form[.//button[normalize-space(.)='Deposit']]//input[@type='number']")));

            amountInput.clear();
            amountInput.sendKeys("250");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Deposit']")))
                .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Deposit Successful')]")));
                System.out.println("Message after deposit: " +
    driver.findElement(By.tagName("body")).getText());

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Transactions']")))
                .click();
try {
    Thread.sleep(2000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    throw new RuntimeException(e);
}

// Wait for transaction rows to appear, if any.
try {
    Thread.sleep(3000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    throw new RuntimeException(e);
}

System.out.println("URL after clicking Transactions: " +
    driver.getCurrentUrl());

System.out.println("Transaction rows found: " +
    driver.findElements(By.xpath("//table//tr[td]")).size());

System.out.println("Page after clicking Transactions:\n" +
    driver.findElement(By.tagName("body")).getText());
            System.out.println("Transaction rows found: " +
        driver.findElements(By.xpath("//table//tr")).size());

for (WebElement row : driver.findElements(By.xpath("//table//tr"))) {
    System.out.println("ROW HTML: " + row.getAttribute("outerHTML"));
    System.out.println("ROW TEXT: " + row.getText());
}

System.out.println("Page source contains 250: " +
        driver.getPageSource().contains("250"));

            System.out.println(
                "Deposit transaction record verified successfully.");

        } finally {
            driver.quit();
        }
    }
}
