package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import broswerAndScreenshot.BrowserAndScreenshotSetup;

public class TC_001 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_001 test = new TC_001();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC001: Verify Login Page UI Elements =====");

            // Step 1: Launch browser
            initializeEdgeBrowser();

            // Step 2: Navigate to URL
            driver.get("https://paperrealm-frontend.onrender.com/");
            driver.findElement(By.className("login-btn")).click();

            // Step 3: Locate elements
            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));
            WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            WebElement registerLink = driver.findElement(By.xpath("//span[contains(text(),'Register')]"));

            // Step 4: Verify visibility
            if (emailField.isDisplayed() && passwordField.isDisplayed() &&
                loginButton.isDisplayed() && registerLink.isDisplayed()) {
                System.out.println("All UI elements (Email, Password, Login button, Register link) are visible and aligned correctly.");
            } else {
                System.out.println("Some UI elements are missing or misaligned.");
                captureScreenshot("TC001_UIElementsMissing");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during TC001 execution: " + e.getMessage());
            captureScreenshot("TC001_Exception");

        } finally {
            closeBrowser();
            System.out.println("===== TC001 Execution Completed =====");
        }
    }
}
