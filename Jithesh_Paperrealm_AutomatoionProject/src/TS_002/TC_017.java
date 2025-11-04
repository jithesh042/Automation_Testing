package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_017 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_017 test = new TC_017();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_017: Enter invalid email format =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Email input field and Register button
            WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email']"));
            WebElement registerButton = driver.findElement(By.xpath("//button[text()='Register']"));

            // 🔹 Step 4: Enter invalid email
            String invalidEmail = "johnmail.com";
            emailField.clear();
            emailField.sendKeys(invalidEmail);
            Thread.sleep(1000);

            // 🔹 Step 5: Click Register
            registerButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Locate error message element
            WebElement emailErrorElement = driver.findElement(By.id("emailError")); // Replace with actual error element
            String errorText = emailErrorElement.getText();

            // 🔹 Step 7: Validate error message
            if (errorText.contains("Enter a valid email address")) {
                System.out.println("✅ Correct validation message displayed: " + errorText);
            } else {
                System.out.println("❌ Validation message missing or incorrect. Displayed: " + errorText);
                captureScreenshot("TC017_InvalidEmailFormat");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_017 execution: " + e.getMessage());
            captureScreenshot("TC017_Exception");

        } finally {
            // 🔹 Step 8: Close Browser
            closeBrowser();
        }
    }
}
