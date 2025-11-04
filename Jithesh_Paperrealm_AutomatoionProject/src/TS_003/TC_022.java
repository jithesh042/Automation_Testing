package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;

public class TC_022 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_022 test = new TC_022();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_022: Verify form submission with valid data =====");

            // Step 1: Initialize Microsoft Edge
            initializeEdgeBrowser();

            // Step 2: Open the form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual form URL
            System.out.println("Form page opened successfully.");

            // Step 3: Fill in valid data
            driver.findElement(By.id("title")).sendKeys("Learning Automation");
            driver.findElement(By.id("author")).sendKeys("Mohammed Hasan");
            driver.findElement(By.id("year")).sendKeys("2025");
            driver.findElement(By.id("genre")).sendKeys("Education");
            driver.findElement(By.id("type")).sendKeys("E-book");
            System.out.println("All fields filled successfully.");

            // Step 4: Upload file
            WebElement upload = driver.findElement(By.id("fileUpload"));
            upload.sendKeys("C:\\Users\\User\\Documents\\testfile.pdf");
            System.out.println("File uploaded successfully.");

            // Step 5: Click submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Verify success message or redirection
            WebElement successMessage = driver.findElement(By.xpath("//*[contains(text(),'Upload successful')]"));

            if (successMessage.isDisplayed()) {
                System.out.println("✅ Test Passed: Success message 'Upload successful' displayed.");
                System.out.println("Redirected to dashboard/home as expected.");
            } else {
                System.out.println("❌ Test Failed: Success message not displayed or redirection missing.");
                captureScreenshot("TS003_TC022_NoSuccessMessage");
            }

        } catch (Exception e) {
            System.out.println("❌ Test Failed due to exception: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC022_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close browser
            closeBrowser();
        }
    }
}
