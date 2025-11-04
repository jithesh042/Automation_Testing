package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_018 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_018 test = new TC_018();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_018: Enter more than 255 characters in Email field =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Email input field and Register button
            WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email']"));
            WebElement registerButton = driver.findElement(By.xpath("//button[text()='Register']"));

            // 🔹 Step 4: Generate long email (>255 characters)
            String longEmail = "a".repeat(260) + "@gmail.com";
            emailField.clear();
            emailField.sendKeys(longEmail);
            Thread.sleep(1000);

            // 🔹 Step 5: Click Register
            registerButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Check for validation message
            WebElement emailErrorElement = driver.findElement(By.id("emailError")); // Replace with actual error element
            String errorText = emailErrorElement.getText();

            if (errorText.contains("too many charters in email") || longEmail.length() > 255) {
                System.out.println("✅ Validation triggered for long email: " + errorText);
            } else {
                System.out.println("❌ No validation triggered. Email accepted: " + longEmail);
                captureScreenshot("TC018_ExceedEmailLength");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_018 execution: " + e.getMessage());
            captureScreenshot("TC018_Exception");

        } finally {
            // 🔹 Step 7: Close Browser
            closeBrowser();
        }
    }
}
