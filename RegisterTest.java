package com.railway.RailwayReservationSystem;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest{
	@Test
    public void verifyRegistrationPage() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(
            url.contains("irctc.co.in"),
            "Registration Website Not Opened"
        );

        System.out.println("Registration Website Verified");
    }
}