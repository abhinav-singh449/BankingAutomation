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
import java.util.List;

public class CustomerSelectionTests {

    @Test
    public void testCustomerDropdownOptions() {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get(
                "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(.)='Customer Login']")))
                .click();

            WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("userSelect")));

            Select customerSelect = new Select(dropdown);
            List<WebElement> options = customerSelect.getOptions();

            Assert.assertTrue(
                options.size() >= 6,
                "Expected a placeholder and at least five customer options.");

            Assert.assertTrue(
                options.stream().anyMatch(
                    option -> option.getText().trim().equals("Harry Potter")),
                "Harry Potter should be available in the customer dropdown.");

            Assert.assertTrue(
                options.stream().anyMatch(
                    option -> option.getText().trim().equals("Hermoine Granger")),
                "Hermoine Granger should be available in the customer dropdown.");

            System.out.println("Customer dropdown options verified successfully.");

        } finally {
            driver.quit();
        }
    }
}