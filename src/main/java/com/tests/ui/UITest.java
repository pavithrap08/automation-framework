package com.tests.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UITest {

    public static String failTest() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://example.com");
            driver.findElement(By.id("wrong-id"));
            driver.quit();
            return "PASSED";
        } catch (Exception e) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
            throw new RuntimeException("UI Test Failed");
        }
    }
}
