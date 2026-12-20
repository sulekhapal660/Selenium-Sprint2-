package com.railway.RailwayReservationSystem;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest{
	 @Test(priority = 1)
	    public void verifyTitle() {

	        WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(15));

	        wait.until(d ->
	            d.getTitle() != null &&
	            !d.getTitle().trim().isEmpty()
	        );

	        String title = driver.getTitle();

	        System.out.println("Page Title: " + title);

	        Assert.assertFalse(
	            title.trim().isEmpty(),
	            "Page Title is Empty"
	        );

	        System.out.println("Title Verified Successfully");
	    }

	    @Test(priority = 2)
	    public void verifyURL() {

	        String url = driver.getCurrentUrl();

	        System.out.println("Website URL: " + url);

	        Assert.assertTrue(
	            url.contains("irctc.co.in"),
	            "Incorrect Website URL"
	        );

	        System.out.println("URL Verified Successfully");
	    }

	    @Test(priority = 3)
	    public void verifyHomePage() {

	        Assert.assertTrue(
	            driver.getCurrentUrl().contains("irctc.co.in"),
	            "Homepage Not Opened"
	        );

	        System.out.println("Homepage Verified Successfully");
	    }

	    @Test(priority = 4)
	    public void verifyWebsiteOpened() {

	        Assert.assertTrue(
	            driver.getCurrentUrl().startsWith("https://"),
	            "Website is Not Secure"
	        );

	        System.out.println("Website Opened Successfully");
	    }
	}