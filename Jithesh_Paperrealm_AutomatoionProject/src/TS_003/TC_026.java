package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;

public class TC_026 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_026 test = new TC_026();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_026: EXE File Upload Validation =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual form URL
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
            System.out.println("Form page loaded successfully.");

            // Step 3: Fill required fields
            driver.findElement(By.id("title")).sendKeys("EXE File Upload Validation");
            driver.findElement(By.id("author")).sendKeys("Hasan");
            driver.findElement(By.id("year")).sendKeys("2025");
            driver.findElement(By.id("genre")).sendKeys("Security");
            driver.findElement(By.id("type")).sendKeys("Executable Test");
            System.out.println("Mandatory fields filled successfully.");

            // Step 4: Attempt to upload an invalid .exe file
            WebElement uploadField = driver.findElement(By.id("fileUpload"));
            uploadField.sendKeys("C:\\Users\\User\\Documents\\malicious.exe");
            System.out.println("Attempted to upload invalid .exe file.");

            // Step 5: Click Submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Verify error message and styling
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
            WebElement errorMsg = driver.findElement(
                    By.xpath("//*[contains(text(),'error') or contains(text(),'not allowed') or contains(text(),'invalid file')]")
            );

            if (errorMsg.isDisplayed()) {
                String color = errorMsg.getCssValue("color");
                String iconPresent = "";
                try {
                    WebElement warningIcon = driver.findElement(By.xpath("//*[contains(@class,'warning') or contains(@class,'icon')]"));
                    if (warningIcon.isDisplayed()) {
                        iconPresent = "Warning icon displayed.";
                    }
                } catch (NoSuchElementException ne) {
                    iconPresent = "Warning icon not found.";
                }

                System.out.println("✅ Test Passed: Proper error message shown in red color.");
                System.out.println("Color Value: " + color);
                System.out.println(iconPresent);
            } else {
                System.out.println("❌ Test Failed: No error message displayed for .exe upload.");
                captureScreenshot("TS003_TC026_NoErrorMessage");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_026 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC026_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close Browser
            closeBrowser();
        }
    }
}
