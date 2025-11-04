package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_011 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_011 test = new TC_011();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_011: Enter numeric/special characters in Name field =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Name input field
            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));

            // 🔹 Step 4: Enter numeric/special characters
            String invalidName = "John@123";
            nameField.clear();
            nameField.sendKeys(invalidName);
            Thread.sleep(1000);

            // 🔹 Step 5: Validate error message
            WebElement nameErrorElement = driver.findElement(By.id("nameError")); // Replace with actual error element ID/class
            String errorText = nameErrorElement.getText();

            if (errorText.contains("Name should contain only letters")) {
                System.out.println("✅ Correct validation message displayed: " + errorText);
            } else {
                System.out.println("❌ Validation message missing or incorrect. Displayed: " + errorText);
                captureScreenshot("TC011_InvalidNameInput");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_011 execution: " + e.getMessage());
            captureScreenshot("TC011_Exception");

        } finally {
            // 🔹 Step 6: Close Browser
            closeBrowser();
        }
    }
}
