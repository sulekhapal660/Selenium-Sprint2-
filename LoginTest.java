package com.railway.RailwayReservationSystem;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
	 @Test
	    public void verifyLoginPage() {

	        String url = driver.getCurrentUrl();

	        Assert.assertTrue(
	            url.contains("irctc.co.in"),
	            "Website Not Opened"
	        );

	        System.out.println("Login Website Verified");
	    }
	}