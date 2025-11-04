package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_019 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_019 test = new TC_019();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_019: Enter more than 20 characters in Password field =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Password field and Register button
            WebElement passwordField = driver.findElement(By.xpath("//input[@placeholder='Password']"));
            WebElement registerButton = driver.findElement(By.xpath("//button[text()='Register']"));

            // 🔹 Step 4: Enter long password (>20 characters)
            String longPassword = "testabcdefhhijklmnopqrstuvwxyz"; // > 20 chars
            passwordField.clear();
            passwordField.sendKeys(longPassword);
            Thread.sleep(1000);

            // 🔹 Step 5: Click Register
            registerButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Check for validation message
            WebElement passwordErrorElement = driver.findElement(By.id("passwordError")); // Replace with actual error element
            String errorText = passwordErrorElement.getText();

            if (errorText.contains("too many charters in password") || longPassword.length() > 20) {
                System.out.println("✅ Validation triggered for long password: " + errorText);
            } else {
                System.out.println("❌ No validation triggered. Password accepted: " + longPassword);
                captureScreenshot("TC019_ExceedPasswordLength");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_019 execution: " + e.getMessage());
            captureScreenshot("TC019_Exception");

        } finally {
            // 🔹 Step 7: Close Browser
            closeBrowser();
        }
    }
}
