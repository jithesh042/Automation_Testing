package TS_003;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.*;

public class TC_027 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) {
        TC_027 test = new TC_027();
        test.executeTest();
    }

    public void executeTest() {
        try {
            System.out.println("===== Executing TS_003 - TC_027: Invalid Image Format Upload =====");

            // Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // Step 2: Navigate to form page
            driver.get("https://example.com/form-page"); // 🔸 Replace with actual form URL
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
            System.out.println("Form page loaded successfully.");

            // Step 3: Fill all required text fields
            WebElement title = driver.findElement(By.id("title"));
            WebElement author = driver.findElement(By.id("author"));
            WebElement year = driver.findElement(By.id("year"));
            WebElement genre = driver.findElement(By.id("genre"));
            WebElement type = driver.findElement(By.id("type"));

            title.sendKeys("Invalid Image Format Test");
            author.sendKeys("Hasan");
            year.sendKeys("2025");
            genre.sendKeys("Testing");
            type.sendKeys("Image Upload");
            System.out.println("Text fields filled successfully.");

            // Step 4: Upload invalid image format (.txt)
            WebElement upload = driver.findElement(By.id("imageUpload"));
            upload.sendKeys("C:\\Users\\User\\Documents\\invalid_image.txt");
            System.out.println("Attempted to upload invalid image format (.txt).");

            // Step 5: Click Submit
            driver.findElement(By.id("submitBtn")).click();
            System.out.println("Submit button clicked.");

            // Step 6: Verify behavior after invalid upload
            boolean textValuesRetained =
                    title.getAttribute("value").equals("Invalid Image Format Test") &&
                    author.getAttribute("value").equals("Hasan") &&
                    year.getAttribute("value").equals("2025");

            String fileInputValue = upload.getAttribute("value"); // Should be empty if reset

            if (textValuesRetained && (fileInputValue == null || fileInputValue.isEmpty())) {
                System.out.println("✅ Test Passed: Text fields retained and file input reset.");
            } else {
                System.out.println("❌ Test Failed: Text fields or file input not handled correctly.");
                captureScreenshot("TS003_TC027_InvalidImage");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception during TC_027 execution: " + e.getMessage());
            try {
                captureScreenshot("TS003_TC027_Exception");
            } catch (InterruptedException ex) {
                System.out.println("Screenshot capture interrupted: " + ex.getMessage());
            }

        } finally {
            // Step 7: Close Browser
            closeBrowser();
        }
    }
}
