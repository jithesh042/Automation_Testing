package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_021 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_021 test = new TC_021();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_021: Verify form submission and response validation =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual form URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("Opened form page successfully.");

            // Step 3: Fill all required fields with valid data
            driver.findElement(By.id("title")).sendKeys("Valid Book Title");
            driver.findElement(By.id("author")).sendKeys("Jane Doe");
            driver.findElement(By.id("year")).sendKeys("2025");
            driver.findElement(By.id("genre")).sendKeys("Science");
            driver.findElement(By.id("type")).sendKeys("Hardcover");
            System.out.println("All input fields filled successfully.");

            // Step 4: File upload
            WebElement upload = driver.findElement(By.id("fileUpload"));
            upload.sendKeys("C:\\Users\\User\\Documents\\validfile.pdf");
            System.out.println("File uploaded successfully.");

            // Step 5: Click Submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Validate success message
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            WebElement successToast = driver.findElement(By.xpath("//div[contains(text(),'Success')]"));

            if (successToast.isDisplayed()) {
                System.out.println("✅ Test Passed: Form submitted successfully and success message appeared.");
            } else {
                System.out.println("❌ Test Failed: Success message not displayed.");
                captureScreenshot("TS003_TC021_NoSuccessToast");
            }

            // Step 7: (Optional) Validate data mapping
            System.out.println("📋 Validation Step: Check if data saved correctly in MongoDB or backend logs.");

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_021 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC021_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 8: Close Browser
            closeBrowser();
        }
    }
}
