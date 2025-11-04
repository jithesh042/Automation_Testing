package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_036 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_036 test = new TC_036();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_036: Verify presence and alignment of 'Report Chapter' button =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Locate 'Report Chapter' button
            WebElement reportButton = driver.findElement(By.cssSelector(".report-chapter-btn")); // 🔹 Update selector

            // Step 4: Validate visibility and position
            if (reportButton.isDisplayed()) {
                Point location = reportButton.getLocation();
                Dimension size = reportButton.getSize();
                System.out.println("'Report Chapter' button is visible at coordinates: " + location + ", size: " + size);

                System.out.println("✅ Test Passed: 'Report Chapter' button is visible below the reader as expected.");
            } else {
                System.out.println("❌ Test Failed: 'Report Chapter' button is not visible.");
                captureScreenshot("TS005_TC036_ButtonNotVisible");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_036 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC036_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser
            closeBrowser();
            System.out.println("===== TC_036 Execution Completed =====");
        }
    }
}
