package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_014 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_014 test = new TC_014();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_014: Leave Name field empty and click Register =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Name field and other required fields
            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));
            WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email']"));
            WebElement passwordField = driver.findElement(By.xpath("//input[@placeholder='Password']"));
            WebElement registerButton = driver.findElement(By.xpath("//button[text()='Register']"));

            // 🔹 Step 4: Leave Name empty, fill other required fields
            nameField.clear(); // Keep empty
            emailField.clear();
            emailField.sendKeys("testuser@example.com");
            passwordField.clear();
            passwordField.sendKeys("Test@1234");
            Thread.sleep(1000);

            // 🔹 Step 5: Click Register
            registerButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Validate error message
            WebElement nameErrorElement = driver.findElement(By.id("nameError")); // Replace with actual error element locator
            String errorText = nameErrorElement.getText();

            if (errorText.contains("Name is required")) {
                System.out.println("✅ Correct validation message displayed: " + errorText);
            } else {
                System.out.println("❌ Validation message missing or incorrect. Displayed: " + errorText);
                captureScreenshot("TC014_NameEmpty");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_014 execution: " + e.getMessage());
            captureScreenshot("TC014_Exception");

        } finally {
            // 🔹 Step 7: Close Browser
            closeBrowser();
        }
    }
}
