package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_024 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_024 test = new TC_024();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_024: Submit form with only mandatory fields =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual form URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Form page loaded successfully.");

            // Step 3: Fill only mandatory fields
            driver.findElement(By.id("title")).sendKeys("Minimal Submission");
            driver.findElement(By.id("author")).sendKeys("Hasan");
            driver.findElement(By.id("year")).sendKeys("2025");
            System.out.println("Mandatory fields filled successfully.");

            // Step 4: Leave optional fields blank intentionally
            System.out.println("Optional fields (genre, type, file upload) left blank.");

            // Step 5: Submit the form
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Verify success message
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            WebElement successMessage = driver.findElement(
                    By.xpath("//*[contains(text(),'Success') or contains(text(),'submitted')]")
            );

            if (successMessage.isDisplayed()) {
                System.out.println("✅ Test Passed: Successfully submitted with only required fields.");
            } else {
                System.out.println("❌ Test Failed: Form did not submit with required fields only.");
                captureScreenshot("TS003_TC024_NoSuccessMessage");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_024 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC024_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close Browser
            closeBrowser();
        }
    }
}
