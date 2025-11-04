package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_037 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_037 test = new TC_037();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_037: Click 'Report Chapter' button and validate popup/form =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Locate and click 'Report Chapter' button
            WebElement reportButton = driver.findElement(By.cssSelector(".report-chapter-btn")); // 🔹 Update selector
            reportButton.click();
            System.out.println("'Report Chapter' button clicked.");

            // Step 4: Wait for popup/form to appear
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            WebElement reportPopup = driver.findElement(By.cssSelector(".report-popup")); // 🔹 Update selector
            if (reportPopup.isDisplayed()) {
                System.out.println("✅ Report popup/form appeared successfully.");
            } else {
                System.out.println("❌ Report popup/form did not appear.");
                captureScreenshot("TS005_TC037_PopupNotVisible");
            }

            // Step 5: Submit report (optional: fill form if required)
            WebElement submitBtn = reportPopup.findElement(By.cssSelector(".submit-report")); // 🔹 Update selector
            submitBtn.click();
            System.out.println("Submit button clicked on report popup.");

            // Step 6: Validate success alert/message
            WebElement successAlert = driver.findElement(By.cssSelector(".alert-success")); // 🔹 Update selector
            if (successAlert.isDisplayed()) {
                System.out.println("✅ Test Passed: Success alert displayed after reporting chapter.");
            } else {
                System.out.println("❌ Test Failed: No success alert displayed after reporting.");
                captureScreenshot("TS005_TC037_NoSuccessAlert");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_037 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC037_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close browser
            closeBrowser();
            System.out.println("===== TC_037 Execution Completed =====");
        }
    }
}
