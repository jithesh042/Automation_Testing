package TS_001;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_007 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_007 test = new TC_007();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_007: Enter more than 255 characters in Email field =====");

            // 🔹 Step 1: Initialize Edge browser (or Chrome if you add method in parent)
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Login page
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Email input field & Login button
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

            // 🔹 Step 4: Generate and enter long email (>255 chars)
            String longEmail = "a".repeat(260) + "@gmail.com";
            emailField.clear();
            emailField.sendKeys(longEmail);
            Thread.sleep(1000);

            // 🔹 Step 5: Submit form
            loginButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Validate email length and HTML5 message
            String enteredValue = emailField.getAttribute("value");
            String validationMessage = emailField.getAttribute("validationMessage");

            if (enteredValue.length() > 255) {
                System.out.println("No validation message appeared. System allowed more than 255 characters.");
                captureScreenshot("TC007_ExceedEmailLength");
            } else if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Validation message displayed for long email: " + validationMessage);
            } else {
                System.out.println("Email length restricted properly or handled correctly.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC_007 execution: " + e.getMessage());
            captureScreenshot("TC007_Exception");

        } finally {
            // 🔹 Step 7: Close Browser
            closeBrowser();
        }
    }
}
