package TS_001;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_004 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_004 test = new TC_004();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC004: Leave email field blank and try to login =====");

            // 🔹 Step 1: Initialize browser from parent class
            initializeEdgeBrowser();

            // 🔹 Step 2: Navigate to URL
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();
            Thread.sleep(2000);

            // 🔹 Step 3: Locate form elements
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));
            WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

            // 🔹 Step 4: Keep Email blank and enter valid password
            passwordField.sendKeys("Password123");
            Thread.sleep(1000);

            // 🔹 Step 5: Click Login to trigger validation
            loginButton.click();
            Thread.sleep(1000);

            // 🔹 Step 6: Capture validation message for blank email
            String validationMessage = emailField.getAttribute("validationMessage");

            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Validation message displayed: " + validationMessage);
            } else {
                System.out.println("No validation message displayed for blank email.");
                captureScreenshot("TC004_BlankEmail_NoValidation");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC004 execution: " + e.getMessage());
            captureScreenshot("TC004_Exception");
        } finally {
            // 🔹 Step 7: Close browser (from parent)
            closeBrowser();
        }
    }
}
