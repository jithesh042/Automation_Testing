package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;

public class TC_025 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_025 test = new TC_025();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_025: Verify invalid file upload rejection =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual URL
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
            System.out.println("Form page loaded successfully.");

            // Step 3: Fill required fields
            driver.findElement(By.id("title")).sendKeys("Invalid File Upload Test");
            driver.findElement(By.id("author")).sendKeys("Hasan");
            driver.findElement(By.id("year")).sendKeys("2025");
            driver.findElement(By.id("genre")).sendKeys("Testing");
            driver.findElement(By.id("type")).sendKeys("Document");
            System.out.println("Mandatory fields filled successfully.");

            // Step 4: Try uploading an invalid .exe file
            WebElement uploadField = driver.findElement(By.id("fileUpload"));
            uploadField.sendKeys("C:\\Users\\User\\Documents\\cover.exe");
            System.out.println("Attempted to upload invalid .exe file.");

            // Step 5: Click Submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Verify error message
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
            WebElement errorMessage = driver.findElement(
                    By.xpath("//*[contains(text(),'invalid') or contains(text(),'not allowed') or contains(text(),'Upload failed')]")
            );

            if (errorMessage.isDisplayed()) {
                System.out.println("✅ Test Passed: Upload failed with proper error message displayed.");
            } else {
                System.out.println("❌ Test Failed: Form accepted .exe file without showing error.");
                captureScreenshot("TS003_TC025_NoErrorMessage");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_025 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC025_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close Browser
            closeBrowser();
        }
    }
}
