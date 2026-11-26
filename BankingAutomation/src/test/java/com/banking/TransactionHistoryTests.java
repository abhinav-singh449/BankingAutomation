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

public class TransactionHistoryTests {

    @Test
    public void verifyDepositAppearsInTransactionHistory() {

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

            // Open deposit section
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Deposit']")
            )).click();

            WebElement depositInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//form//input[@type='number']")
                )
            );

            depositInput.clear();
            depositInput.sendKeys("200");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//form//button[normalize-space(.)='Deposit']")
            )).click();

            // Wait for successful deposit confirmation
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Deposit Successful')]")
            ));

            System.out.println("Deposit confirmation received.");

            System.out.println("========== PAGE AFTER DEPOSIT ==========");
System.out.println(driver.findElement(By.tagName("body")).getText());

System.out.println("========== BALANCE-RELATED ELEMENTS ==========");

for (WebElement element : driver.findElements(
        By.xpath("//*[contains(normalize-space(.),'Balance')]"))) {

    if (!element.getText().trim().isEmpty()) {
        System.out.println(
                "Tag: " + element.getTagName()
                + " | Text: " + element.getText()
        );
    }
}
            // Check the account balance after the deposit

System.out.println("Current URL after deposit: " + driver.getCurrentUrl());

            // Open transaction history
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Transactions']")
            )).click();

            // Wait for the transaction history page
wait.until(ExpectedConditions.urlContains("listTx"));

WebElement body = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))
);

// Print the actual page content
System.out.println("========== TRANSACTION HISTORY DEBUG ==========");
System.out.println("Current URL: " + driver.getCurrentUrl());
System.out.println("Page content:");
System.out.println(body.getText());

// Print the actual table structure
System.out.println("Number of tables: "
    + driver.findElements(By.tagName("table")).size());

System.out.println("Number of table rows: "
    + driver.findElements(By.xpath("//table//tr")).size());

System.out.println("Number of table cells: "
    + driver.findElements(By.xpath("//table//td")).size());

// Print each row and its cells
for (WebElement row : driver.findElements(By.xpath("//table//tr"))) {
    System.out.println("ROW: " + row.getText());

    for (WebElement cell : row.findElements(By.tagName("td"))) {
        System.out.println("  CELL: [" + cell.getText() + "]");
    }
}

System.out.println("==============================================");

// Verify that the transaction history page opened
Assert.assertTrue(
    driver.getCurrentUrl().contains("listTx"),
    "Transaction history page did not open."
);


// Verify that at least one transaction record exists
By transactionRows = By.xpath("//table//tr[td]");

wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
    transactionRows, 0
));


// Read the transaction history after the page loads
WebElement historyBody = wait.until(
ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))
);

String transactionHistory = historyBody.getText();

System.out.println("========== TRANSACTION HISTORY DEBUG ==========");
System.out.println("Current URL: " + driver.getCurrentUrl());
System.out.println("History text:\n" + transactionHistory);

System.out.println("========== TABLE ROWS ==========");
for (WebElement row : driver.findElements(By.xpath("//table//tr"))) {
System.out.println("ROW: [" + row.getText() + "]");
}

System.out.println("===============================================");


// Verify that the deposit amount appears in the history
Assert.assertTrue(
    transactionHistory.contains("200"),
    "Deposit of 200 was not found in transaction history."
);

System.out.println("PASS: Deposit of 200 was found in transaction history.");

        } finally {
            driver.quit();
        }
    }
}
