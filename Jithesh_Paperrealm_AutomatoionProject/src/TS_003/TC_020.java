package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;
import java.time.Duration;

public class TC_020 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_020 test = new TC_020();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_020: Verify form submission with valid data =====");

            // Step 1: Initialize Edge Browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page");
            System.out.println("Opened form page successfully.");

            // Step 3: Fill all required fields with valid data
            driver.findElement(By.id("title")).sendKeys("The Great Adventure");
            driver.findElement(By.id("author")).sendKeys("John Smith");
            driver.findElement(By.id("year")).sendKeys("2024");
            driver.findElement(By.id("genre")).sendKeys("Fiction");
            driver.findElement(By.id("type")).sendKeys("E-book");
            System.out.println("All form fields filled successfully.");

            // Step 4: File upload example
            WebElement uploadElement = driver.findElement(By.id("fileUpload"));
            uploadElement.sendKeys("C:\\Users\\User\\Documents\\sample.pdf");
            System.out.println("File uploaded successfully.");

            // Step 5: Click Submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Validate Success message or toast
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            WebElement successToast = driver.findElement(By.xpath("//div[contains(text(),'Success')]"));

            if (successToast.isDisplayed()) {
                System.out.println("✅ Test Passed: Form submitted successfully and success toast appeared.");
            } else {
                System.out.println("❌ Test Failed: Success message not displayed.");
                captureScreenshot("TS003_TC020_NoSuccessToast");
            }

        } catch (Exception e) {
            System.out.println("❌ Test Failed due to exception: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC020_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close Browser
            closeBrowser();
        }
    }
}
