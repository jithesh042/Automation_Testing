package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import broswerAndScreenshot.BrowserAndScreenshotSetup;

public class TC_002 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_002 test = new TC_002();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC002: Enter a valid email address =====");

            // Step 1: Launch browser
            initializeEdgeBrowser();

            // Step 2: Navigate to URL
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();

            // Step 3: Locate Email input field
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));

            // Step 4: Enter valid email
            String testEmail = "testuser@gmail.com";
            emailField.clear();
            emailField.sendKeys(testEmail);
            Thread.sleep(1000);

            // Step 5: Validate input acceptance
            String enteredEmail = emailField.getAttribute("value");

            if (enteredEmail.equals(testEmail)) {
                System.out.println("Email field accepted valid email format correctly.");
            } else {
                System.out.println("Email field did not accept valid email correctly.");
                captureScreenshot("TC002_EmailInputMismatch");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC002 execution: " + e.getMessage());
            captureScreenshot("TC002_Exception");

        } finally {
            closeBrowser();
            System.out.println("===== TC002 Execution Completed =====");
        }
    }
}
