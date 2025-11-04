package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_033 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_033 test = new TC_033();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_033: Verify chapter title and number displayed at the top =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page URL
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Locate chapter title element
            WebElement chapterTitle = driver.findElement(By.cssSelector(".chapter-title")); // 🔹 Update selector as per page

            // Step 4: Validate title text
            String expectedTitle = "Solo Leveling - Chapter 1";
            String actualTitle = chapterTitle.getText().trim();
            System.out.println("Found chapter title: " + actualTitle);

            if (actualTitle.equals(expectedTitle) && chapterTitle.isDisplayed()) {
                System.out.println("✅ Test Passed: Chapter title and number are visible and correctly formatted.");
            } else {
                System.out.println("❌ Test Failed: Chapter title does not match expected value or not visible.");
                captureScreenshot("TS005_TC033_TitleMismatch");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_033 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC033_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser
            closeBrowser();
            System.out.println("===== TC_033 Execution Completed =====");
        }
    }
}
