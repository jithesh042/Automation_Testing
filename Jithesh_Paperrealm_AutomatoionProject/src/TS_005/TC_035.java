package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_035 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_035 test = new TC_035();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_035: Handle invalid chapter link or disconnected network =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to invalid chapter URL (simulate wrong URL or network issue)
            driver.get("https://example.com/invalid-chapter-link"); // 🔹 Replace with invalid URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Attempted to open invalid chapter URL.");

            // Step 3: Check for error message
            WebElement errorMsg = driver.findElement(By.cssSelector(".error-message")); // 🔹 Update selector for your app
            String errorText = errorMsg.getText().trim();
            System.out.println("Error message displayed: " + errorText);

            if (errorMsg.isDisplayed() && (errorText.contains("refused to connect") || errorText.contains("not found"))) {
                System.out.println("✅ Test Passed: Appropriate error message displayed for invalid link or network disconnect.");
            } else {
                System.out.println("❌ Test Failed: No proper error message displayed for invalid link.");
                captureScreenshot("TS005_TC035_ErrorMessageFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_035 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC035_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 4: Close browser
            closeBrowser();
            System.out.println("===== TC_035 Execution Completed =====");
        }
    }
}
