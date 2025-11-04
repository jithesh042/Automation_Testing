package TS_004;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;
import java.util.List;

public class TC_032 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_032 test = new TC_032();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_032: Inspect book card CSS properties =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to the book listing page
            driver.get("https://example.com/book-listing"); // 🔹 Replace with actual URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened Book Listing page successfully.");

            // Step 3: Locate all book cards
            List<WebElement> cards = driver.findElements(By.cssSelector(".book-card")); // 🔹 Update selector
            if (cards.isEmpty()) {
                throw new Exception("No book cards found on the page.");
            }

            // Step 4: Validate CSS properties of the first card (example)
            WebElement card = cards.get(0);
            String padding = card.getCssValue("padding");
            String margin = card.getCssValue("margin");
            String borderRadius = card.getCssValue("border-radius");
            String boxShadow = card.getCssValue("box-shadow");
            String fontFamily = card.getCssValue("font-family");

            System.out.println("Card CSS properties:");
            System.out.println("Padding: " + padding);
            System.out.println("Margin: " + margin);
            System.out.println("Border-radius: " + borderRadius);
            System.out.println("Box-shadow: " + boxShadow);
            System.out.println("Font-family: " + fontFamily);

            // Simple validation: Check for shadow and rounded borders
            if (!borderRadius.equals("0px") && boxShadow.contains("rgba")) {
                System.out.println("✅ Test Passed: Card has rounded corners and shadow.");
            } else {
                System.out.println("❌ Test Failed: Card does not meet UI design requirements.");
                captureScreenshot("TS003_TC032_CSSValidationFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_032 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC032_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser
            closeBrowser();
            System.out.println("===== TC_032 Execution Completed =====");
        }
    }
}
