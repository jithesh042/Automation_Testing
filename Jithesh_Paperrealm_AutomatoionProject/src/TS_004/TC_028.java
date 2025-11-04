package TS_004;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_028 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_028 test = new TC_028();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_028: Verify book listing page displays book cards correctly =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to the book listing page
            driver.get("https://example.com/book-listing"); // 🔹 Replace with actual book listing URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened Book Listing page successfully.");

            // Step 3: Verify that at least one book card is visible
            WebElement bookCard = driver.findElement(By.cssSelector(".book-card")); // 🔹 Update selector based on your app
            WebElement title = bookCard.findElement(By.cssSelector(".book-title"));
            WebElement author = bookCard.findElement(By.cssSelector(".book-author"));
            WebElement image = bookCard.findElement(By.tagName("img"));

            // Step 4: Validate if all details are displayed properly
            if (bookCard.isDisplayed() && image.isDisplayed()
                    && !title.getText().isEmpty() && !author.getText().isEmpty()) {

                System.out.println("✅ Test Passed: Book card displays title, image, and author correctly.");
            } else {
                System.out.println("❌ Test Failed: Book card not displaying expected details.");
                captureScreenshot("TS003_TC028_BookCardValidationFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_028 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC028_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser after test execution
            closeBrowser();
            System.out.println("===== TC_028 Execution Completed =====");
        }
    }
}
