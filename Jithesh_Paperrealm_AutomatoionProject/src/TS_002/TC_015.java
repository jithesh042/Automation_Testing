package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_015 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_015 test = new TC_015();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_015: Enter numbers or symbols in Name field =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Name field
            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));

            // 🔹 Step 4: Enter invalid name with numbers/symbols
            String invalidName = "John@123";
            nameField.clear();
            nameField.sendKeys(invalidName);
            Thread.sleep(1000);

            // 🔹 Step 5: Locate error message element
            WebElement nameErrorElement = driver.findElement(By.id("nameError")); // Replace with actual error element locator
            String errorText = nameErrorElement.getText();

            // 🔹 Step 6: Validate error message
            if (errorText.contains("Name should contain only alphabets")) {
                System.out.println("✅ Correct validation message displayed: " + errorText);
            } else {
                System.out.println("❌ Validation message missing or incorrect. Displayed: " + errorText);
                captureScreenshot("TC015_InvalidNameInput");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_015 execution: " + e.getMessage());
            captureScreenshot("TC015_Exception");

        } finally {
            // 🔹 Step 7: Close Browser
            closeBrowser();
        }
    }
}
