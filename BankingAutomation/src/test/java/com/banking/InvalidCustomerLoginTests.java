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

public class InvalidCustomerLoginTests {


@Test
public void verifyNoCustomerIsSelectedInitially() {

    WebDriver driver = new ChromeDriver();

    try {
        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        driver.get(
            "https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[normalize-space(.)='Customer Login']")
        )).click();

        WebElement customerDropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("userSelect")
            )
        );

        Select select = new Select(customerDropdown);

       Assert.assertEquals(
select.getFirstSelectedOption().getText().trim(),
"---Your Name---",
"A customer is already selected by default."
);


        System.out.println(
            "Verified: No customer is selected by default."
        );

    } finally {
        driver.quit();
    }
}

}
