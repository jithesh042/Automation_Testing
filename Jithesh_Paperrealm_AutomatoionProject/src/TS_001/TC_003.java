package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import broswerAndScreenshot.BrowserAndScreenshotSetup;

public class TC_003 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_003 test = new TC_003();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC003: Enter an invalid email format =====");

            // Step 1: Launch browser
            initializeEdgeBrowser();

            // Step 2: Navigate to URL
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();
            Thread.sleep(2000);

            // Step 3: Locate Email input field
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));

            // Step 4: Enter invalid email
            String invalidEmail = "testuser.com"; // Missing '@'
            emailField.clear();
            emailField.sendKeys(invalidEmail);
            Thread.sleep(1000);

            // Step 5: Click Login button to trigger validation
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            loginButton.click();
            Thread.sleep(1000);

            // Step 6: Retrieve browser’s built-in validation message
            String validationMessage = emailField.getAttribute("validationMessage");

            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Error message displayed for invalid email: " + validationMessage);
            } else {
                System.out.println("No validation message displayed for invalid email format.");
                captureScreenshot("TC003_InvalidEmail_NoValidation");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC003 execution: " + e.getMessage());
            captureScreenshot("TC003_Exception");

        } finally {
            closeBrowser();
            System.out.println("===== TC003 Execution Completed =====");
        }
    }
}
