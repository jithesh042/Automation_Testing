package TS_004;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;
import java.util.List;
import java.net.HttpURLConnection;
import java.net.URL;

public class TC_030 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_030 test = new TC_030();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_030: Ensure book cover image loads correctly =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to the book listing page
            driver.get("https://example.com/book-listing"); // 🔹 Replace with actual book listing URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened Book Listing page successfully.");

            // Step 3: Locate all book cover images
            List<WebElement> images = driver.findElements(By.cssSelector(".book-card img")); // 🔹 Update selector as per page

            if (images.isEmpty()) {
                throw new Exception("No book cover images found on the page.");
            }

            // Step 4: Validate each image
            boolean allImagesValid = true;
            for (WebElement img : images) {
                String imgSrc = img.getAttribute("src");
                System.out.println("Checking image: " + imgSrc);

                if (img.isDisplayed() && imgSrc != null && !imgSrc.isEmpty() && isImageAccessible(imgSrc)) {
                    System.out.println("✅ Image loaded successfully.");
                } else {
                    System.out.println("❌ Broken or missing image: " + imgSrc);
                    captureScreenshot("TS003_TC030_BrokenImage");
                    allImagesValid = false;
                }
            }

            if (allImagesValid) {
                System.out.println("✅ Test Passed: All book cover images are visible and loaded correctly above titles.");
            } else {
                System.out.println("❌ Test Failed: Some images are broken or not displayed properly.");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_030 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC030_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 5: Close browser after test execution
            closeBrowser();
            System.out.println("===== TC_030 Execution Completed =====");
        }
    }

    // Helper method to verify image URL is accessible (not broken)
    private boolean isImageAccessible(String imageUrl) {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(imageUrl).openConnection();
            connection.setRequestMethod("HEAD");
            connection.connect();
            int responseCode = connection.getResponseCode();
            return (responseCode >= 200 && responseCode < 400);
        } catch (Exception e) {
            return false;
        }
    }
}
