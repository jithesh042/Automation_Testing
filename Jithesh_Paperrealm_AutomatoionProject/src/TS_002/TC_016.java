package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_016 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_016 test = new TC_016();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_016: Enter a valid email address =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Email input field
            WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email']"));

            // 🔹 Step 4: Enter valid email
            String validEmail = "john@gmail.com";
            emailField.clear();
            emailField.sendKeys(validEmail);
            Thread.sleep(1000);

            // 🔹 Step 5: Verify input value and check for validation
            String enteredValue = emailField.getAttribute("value");
            String validationMessage = emailField.getAttribute("validationMessage"); // HTML5 validation

            if (enteredValue.equals(validEmail) && (validationMessage == null || validationMessage.isEmpty())) {
                System.out.println("✅ Email field accepted valid input: " + enteredValue);
            } else {
                System.out.println("❌ Email validation failed. Entered: " + enteredValue + ", Message: " + validationMessage);
                captureScreenshot("TC016_InvalidEmailInput");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_016 execution: " + e.getMessage());
            captureScreenshot("TC016_Exception");

        } finally {
            // 🔹 Step 6: Close Browser
            closeBrowser();
        }
    }
}
