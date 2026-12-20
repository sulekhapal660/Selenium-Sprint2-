package com.railway.RailwayReservationSystem;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TrainSearchResultTest extends BaseTest {
	 @Test
	    public void verifyTrainSearchResults() {

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(45));

	        try {

	            // Step 1: Verify Website

	            Assert.assertTrue(
	                driver.getCurrentUrl().contains("irctc.co.in"),
	                "IRCTC Website Not Opened"
	            );

	            System.out.println("IRCTC Website Verified");

	            // Step 2: Select English Language if popup appears

	            List<WebElement> englishButtons =
	                driver.findElements(
	                    By.xpath("//button[normalize-space()='English']")
	                );

	            if (!englishButtons.isEmpty()
	                    && englishButtons.get(0).isDisplayed()) {

	                englishButtons.get(0).click();

	                wait.until(
	                    ExpectedConditions.invisibilityOfElementLocated(
	                        By.cssSelector("div.ui-dialog-mask")
	                    )
	                );

	                System.out.println("English Language Selected");
	            }

	            // Step 3: Enter From Station

	            WebElement from = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.id("origin")
	                )
	            );

	            from.click();
	            from.clear();
	            from.sendKeys("New Delhi");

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

	            // Step 4: Enter To Station

	            WebElement to = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.id("destination")
	                )
	            );

	            to.click();
	            to.clear();
	            to.sendKeys("Mumbai");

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

	            // Step 5: Verify Journey Date

	            WebElement date = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.id("jDate")
	                )
	            );

	            Assert.assertTrue(
	                date.isDisplayed(),
	                "Journey Date Not Visible"
	            );

	            System.out.println("Journey Date Verified");

	            // Step 6: Click Search Button

	            WebElement searchButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                    By.cssSelector(
	                        "button.search_btn.train_Search"
	                    )
	                )
	            );

	            searchButton.click();

	            System.out.println("Train Search Button Clicked");

	            // Step 7: Wait for Train Results

	            wait.until(driver ->
	                driver.findElements(
	                    By.cssSelector(
	                        "app-train-avl-enq, .train_avl_enq_box"
	                    )
	                ).stream().anyMatch(WebElement::isDisplayed)
	            );

	            // Step 8: Verify Train Results

	            List<WebElement> trainResults =
	                driver.findElements(
	                    By.cssSelector(
	                        "app-train-avl-enq, .train_avl_enq_box"
	                    )
	                );

	            int visibleTrains = 0;

	            for (WebElement train : trainResults) {

	                if (train.isDisplayed()) {
	                    visibleTrains++;
	                }
	            }

	            Assert.assertTrue(
	                visibleTrains > 0,
	                "Train Search Results Not Displayed"
	            );

	            System.out.println(
	                "Train Search Results Displayed Successfully"
	            );

	            System.out.println(
	                "Visible Train Result Containers: " + visibleTrains
	            );

	            System.out.println(
	                "Train Search Result Test Passed"
	            );

	        } catch (Exception e) {

	            System.out.println(
	                "Train Search Result Test Failed"
	            );

	            System.out.println(
	                "Error: " + e.getMessage()
	            );

	            throw e;
	        }
	    }
	}