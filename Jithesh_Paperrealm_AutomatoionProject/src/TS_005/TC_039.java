package TS_005;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_039 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_039 test = new TC_039();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_005 - TC_039: Add comment and click 'Post Comment' =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to chapter page
            driver.get("https://example.com/solo-leveling-chapter-1"); // 🔹 Replace with actual chapter URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened chapter page successfully.");

            // Step 3: Scroll to comment box
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1000); // Wait for comment box to load
            System.out.println("Scrolled to comment box at bottom of page.");

            // Step 4: Enter comment text
            WebElement commentBox = driver.findElement(By.cssSelector(".comment-textarea")); // 🔹 Update selector
            String commentText = "Great Chapter!";
            commentBox.sendKeys(commentText);
            System.out.println("Entered comment: " + commentText);

            // Step 5: Click 'Post Comment' button
            WebElement postButton = driver.findElement(By.cssSelector(".post-comment-btn")); // 🔹 Update selector
            postButton.click();
            System.out.println("'Post Comment' button clicked.");

            // Step 6: Validate comment appears below input box
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            WebElement latestComment = driver.findElement(By.cssSelector(".comment-list .comment:first-child")); // 🔹 Update selector
            String postedComment = latestComment.getText().trim();

            if (postedComment.equals(commentText)) {
                System.out.println("✅ Test Passed: Comment posted successfully and displayed below the form.");
            } else {
                System.out.println("❌ Test Failed: Comment not displayed correctly.");
                captureScreenshot("TS005_TC039_CommentFail");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_039 execution: " + e.getMessage());
            try {
                captureScreenshot("TS005_TC039_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close browser
            closeBrowser();
            System.out.println("===== TC_039 Execution Completed =====");
        }
    }
}
