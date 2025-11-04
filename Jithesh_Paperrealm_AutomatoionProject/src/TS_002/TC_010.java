package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TC_010 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_010 test = new TC_010();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_010: Enter a valid full name =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate Name input field
            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));

            // 🔹 Step 4: Enter valid full name
            String validName = "John Doe";
            nameField.clear();
            nameField.sendKeys(validName);
            Thread.sleep(1000);

            // 🔹 Step 5: Verify input value
            String enteredValue = nameField.getAttribute("value");
            if (enteredValue.equals(validName)) {
                System.out.println("✅ Name field accepted valid input: " + enteredValue);
            } else {
                System.out.println("❌ Name field did not accept valid input. Current value: " + enteredValue);
                captureScreenshot("TC010_InvalidNameInput");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_010 execution: " + e.getMessage());
            captureScreenshot("TC010_Exception");

        } finally {
            // 🔹 Step 6: Close Browser
            closeBrowser();
        }
    }
}
