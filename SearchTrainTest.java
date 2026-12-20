
package com.railway.RailwayReservationSystem;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTrainTest extends BaseTest {

    @Test
    public void verifySearchTrainPage() {

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        try {

            // Step 1: Verify Railway Website

            Assert.assertTrue(
                driver.getCurrentUrl().contains("irctc.co.in"),
                "Railway Website Not Opened"
            );

            System.out.println("Railway Website Verified");

            // Step 2: Check IRCTC Popup

            System.out.println("Checking IRCTC Popup...");

            java.util.List<WebElement> dialogs =
                driver.findElements(By.cssSelector("div.ui-dialog"));

            for (WebElement dialog : dialogs) {

                if (dialog.isDisplayed()) {

                    System.out.println(
                        "Popup Text: " + dialog.getText()
                    );

                    java.util.List<WebElement> buttons =
                        dialog.findElements(By.tagName("button"));

                    for (WebElement button : buttons) {
                        System.out.println(
                            "Popup Button: " + button.getText()
                        );
                    }
                }
            }

            // Step 3: Select English Language

            WebElement englishButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='English']")
                )
            );

            englishButton.click();

            System.out.println("English Language Selected");

            // Step 4: Wait for Popup to Close

            wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector("div.ui-dialog-mask")
                )
            );

            System.out.println("Language Popup Closed");

            // Step 5: Find From Station

            WebElement from = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("origin")
                )
            );

            from.click();
            from.clear();
            from.sendKeys("New Delhi");

            System.out.println("From Station Text Entered");

            // Step 6: Select From Station

            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(
                        "#pr_id_1_list li[role='option']"
                    )
                )
            );

            from.sendKeys(Keys.ARROW_DOWN);
            from.sendKeys(Keys.ENTER);

            System.out.println("From Station Selected");

            // Step 7: Find To Station

            WebElement to = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("destination")
                )
            );

            to.click();
            to.clear();
            to.sendKeys("Mumbai");

            System.out.println("To Station Text Entered");

            // Step 8: Select To Station

            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(
                        "#pr_id_2_list li[role='option']"
                    )
                )
            );

            to.sendKeys(Keys.ARROW_DOWN);
            to.sendKeys(Keys.ENTER);

            System.out.println("To Station Selected");

            // Step 9: Verify Journey Date

            WebElement date = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("jDate")
                )
            );

            Assert.assertTrue(
                date.isDisplayed(),
                "Journey Date Not Visible"
            );

            System.out.println("Journey Date Field Verified");

            // Step 10: Verify Search Button

            WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector(
                        "button.search_btn.train_Search"
                    )
                )
            );

            Assert.assertTrue(
                searchButton.isEnabled(),
                "Search Button Disabled"
            );

            System.out.println("Search Button Verified");

            System.out.println("Train Search Test Completed");

        } catch (Exception e) {

            System.out.println("Search Train Test Failed");

            System.out.println("Error: " + e.getMessage());

            throw e;
        }
    }
}
