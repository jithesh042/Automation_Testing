package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_034 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_034 test = new TC_034();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_034: Verify chapter PDF/content loads correctly =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page URL
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Wait for embedded content/reader to load
            Thread.sleep(5000); // Adjust wait if content takes longer to load

            // Step 4: Locate the embedded reader element (iframe or div)
            WebElement reader = driver.findElement(By.cssSelector(".chapter-reader")); // 🔹 Update selector

            // Step 5: Validate that content is loaded
            if (reader.isDisplayed() && reader.getAttribute("src") != null && !reader.getAttribute("src").isEmpty()) {
                System.out.println("✅ Test Passed: Chapter content/PDF loaded successfully inside the embedded reader.");
            } else {
                System.out.println("❌ Test Failed: Chapter content/PDF failed to load inside embedded viewer.");
                captureScreenshot("TS005_TC034_ContentLoadFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_034 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC034_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 6: Close browser
            closeBrowser();
            System.out.println("===== TC_034 Execution Completed =====");
        }
    }
}
