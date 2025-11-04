package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;

public class TC_023 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_023 test = new TC_023();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_023: Performance Testing of Form Submission =====");

            // Step 1: Initialize Edge Browser
            initializeEdgeBrowser();

            // Step 2: Open form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with your actual form page URL
            System.out.println("Form page opened successfully.");

            // Step 3: Start performance timer
            long startTime = System.currentTimeMillis();

            // Step 4: Fill in valid data
            driver.findElement(By.id("title")).sendKeys("Performance Testing with Selenium");
            driver.findElement(By.id("author")).sendKeys("Mohammed Hasan");
            driver.findElement(By.id("year")).sendKeys("2025");
            driver.findElement(By.id("genre")).sendKeys("Technology");
            driver.findElement(By.id("type")).sendKeys("Research Paper");
            System.out.println("Form data filled successfully.");

            // Step 5: Upload file
            WebElement upload = driver.findElement(By.id("fileUpload"));
            upload.sendKeys("C:\\Users\\User\\Documents\\performance_test.pdf");
            System.out.println("File uploaded successfully.");

            // Step 6: Submit the form
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 7: Verify confirmation message
            WebElement successMessage = driver.findElement(By.xpath("//*[contains(text(),'Upload successful')]"));

            if (successMessage.isDisplayed()) {
                long endTime = System.currentTimeMillis();
                double responseTime = (endTime - startTime) / 1000.0; // in seconds

                System.out.println("✅ Test Passed: Success message displayed.");
                System.out.println("⏱ Response Time: " + responseTime + " seconds");

                if (responseTime < 3.0) {
                    System.out.println("Performance Test: ✅ Passed (Response time < 3 seconds)");
                } else {
                    System.out.println("Performance Test: ❌ Failed (Response time exceeded 3 seconds)");
                }
            } else {
                System.out.println("❌ Test Failed: Success message not found.");
                captureScreenshot("TS003_TC023_NoSuccessMessage");
            }

        } catch (Exception e) {
            System.out.println("❌ Test Failed due to exception: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC023_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 8: Close Browser
            closeBrowser();
        }
    }
}
