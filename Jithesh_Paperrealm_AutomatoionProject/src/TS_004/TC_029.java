package TS_004;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;
import java.util.List;

public class TC_029 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_029 test = new TC_029();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_029: Inspect book title text on book listing page =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to the book listing page
            driver.get("https://example.com/book-listing"); // 🔹 Replace with actual book listing URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened Book Listing page successfully.");

            // Step 3: Locate all book title elements
            List<WebElement> titles = driver.findElements(By.cssSelector(".book-title")); // 🔹 Update selector as per page
            if (titles.isEmpty()) {
                throw new Exception("No book titles found on the listing page.");
            }

            boolean soloLevelingFound = false;

            // Step 4: Iterate through each title and validate style & text
            for (WebElement title : titles) {
                String titleText = title.getText().trim();
                String fontWeight = title.getCssValue("font-weight");
                String color = title.getCssValue("color");

                System.out.println("Found title: " + titleText);
                if (titleText.equalsIgnoreCase("Solo Leveling")) {
                    soloLevelingFound = true;

                    // Check boldness and color (usually 'bold' = 700 or 800)
                    if ((fontWeight.equals("700") || fontWeight.equals("800")) && color.contains("0, 0, 0")) {
                        System.out.println("✅ Test Passed: 'Solo Leveling' title appears bold, black, and readable.");
                    } else {
                        System.out.println("❌ Test Failed: 'Solo Leveling' title not styled correctly.");
                        captureScreenshot("TS003_TC029_TitleStyleMismatch");
                    }
                    break;
                }
            }

            if (!soloLevelingFound) {
                System.out.println("❌ Test Failed: 'Solo Leveling' title not found on the page.");
                captureScreenshot("TS003_TC029_TitleNotFound");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_029 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC029_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser after test execution
            closeBrowser();
            System.out.println("===== TC_029 Execution Completed =====");
        }
    }
}
