package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_038 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_038 test = new TC_038();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_038: Scroll to bottom and verify comment area =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Scroll to bottom of page
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000); // Wait for any lazy-loaded elements
            System.out.println("Scrolled to bottom of the page.");

            // Step 4: Locate comment text area
            WebElement commentField = driver.findElement(By.cssSelector(".comment-textarea")); // 🔹 Update selector
            if (commentField.isDisplayed() && commentField.isEnabled()) {
                System.out.println("✅ Test Passed: Comment field is visible and interactive at the bottom of the page.");
            } else {
                System.out.println("❌ Test Failed: Comment field not visible or not interactive.");
                captureScreenshot("TS005_TC038_CommentFieldFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_038 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC038_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser
            closeBrowser();
            System.out.println("===== TC_038 Execution Completed =====");
        }
    }
}
