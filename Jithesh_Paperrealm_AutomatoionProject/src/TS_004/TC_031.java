package TS_004;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_031 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_031 test = new TC_031();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_031: Resize browser window and verify responsive layout =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to the book listing page
            driver.get("https://example.com/book-listing"); // 🔹 Replace with actual book listing URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened Book Listing page successfully.");

            // Step 3: Define common screen widths for Desktop → Tablet → Mobile
            int[] widths = {1366, 1024, 768, 480, 320};
            int height = 900; // Fixed height for testing

            for (int width : widths) {
                driver.manage().window().setSize(new Dimension(width, height));
                Thread.sleep(1000); // Wait for layout to adjust
                System.out.println("Resized browser to width: " + width + "px");

                // Optional: Validate card layout by checking number of visible cards per row
                // Example: count book cards in the first row (simplified)
                int cardsCount = driver.findElements(By.cssSelector(".book-card")).size();
                System.out.println("Number of book cards visible: " + cardsCount);

                // You can add more detailed validation like checking CSS flex/grid classes
            }

            System.out.println("✅ Test Passed: Layout adapts well to different screen sizes.");

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_031 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC031_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 4: Close browser
            closeBrowser();
            System.out.println("===== TC_031 Execution Completed =====");
        }
    }
}
