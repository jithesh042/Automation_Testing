package TS_001;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_005 extends BrowserAndScreenshotSetup {  // ✅ Inherit parent setup

    public static void main(String[] args) throws InterruptedException {
        TC_005 test = new TC_005();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC005: Check if Email field accepts only email-type input =====");

            // 🔹 Step 1: Initialize Edge browser (inherited)
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Login page
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Email input field
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));

            // 🔹 Step 4: Enter invalid email format
            String invalidEmail = "user@@mail";
            emailField.clear();
            emailField.sendKeys(invalidEmail);
            Thread.sleep(1000);

            // 🔹 Step 5: Click Login button to trigger validation
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            loginButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Fetch HTML5 validation message
            String validationMessage = emailField.getAttribute("validationMessage");

            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Field rejected invalid email format. Validation message: " + validationMessage);
            } else {
                System.out.println("Field did not show validation message for invalid email format.");
                captureScreenshot("TC005_InvalidEmail_NoValidation");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC005 execution: " + e.getMessage());
            captureScreenshot("TC005_Exception");
        } finally {
            // 🔹 Step 7: Close browser (inherited)
            closeBrowser();
        }
    }
}
