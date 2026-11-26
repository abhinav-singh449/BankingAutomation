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

public class TransactionDateVerificationTests {

    @Test
    public void testTransactionDateIsDisplayed() {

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
            amountInput.sendKeys("175");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form[.//input[@type='number']]//button[normalize-space(.)='Deposit']")))
                .click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Deposit Successful')]")));

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Transactions']")))
                .click();

            WebElement transactionTable = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//table")));

try {
    Thread.sleep(3000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
    throw new RuntimeException(e);
}

System.out.println("TRANSACTION TABLE CONTENT:");
System.out.println(transactionTable.getText());

System.out.println("Transaction rows found: " +
    driver.findElements(By.xpath("//table//tr")).size());

for (WebElement row : driver.findElements(By.xpath("//table//tr"))) {
    System.out.println("ROW TEXT: " + row.getText());
    System.out.println("ROW HTML: " + row.getAttribute("outerHTML"));
}

        } finally {
            driver.quit();
        }
    }
}
