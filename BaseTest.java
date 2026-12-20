package com.railway.RailwayReservationSystem;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

	WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.get("https://www.irctc.co.in/");

        wait.until(d -> !d.getTitle().isEmpty());

        System.out.println("Railway Website Opened");
        System.out.println("Website Title: " + driver.getTitle());
    }

    @AfterMethod
    public void close() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser Closed");
        }
    }
}