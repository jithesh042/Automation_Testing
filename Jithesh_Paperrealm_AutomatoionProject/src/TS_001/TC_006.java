package TS_001;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class TC_006 extends BrowserAndScreenshotSetup{
	
	    public static void main(String[] args) throws InterruptedException {
	        TC_006 test = new TC_006();
	        test.executeTest();
	    }

	    public void executeTest() throws InterruptedException {
	        try {
	            System.out.println("===== Executing TC006: Invalid email input into field =====");

	            // 🔹 Step 1: Initialize Edge or Chrome browser (from parent)
	            initializeEdgeBrowser();  // or create initializeChromeBrowser() if you prefer Chrome

	            // 🔹 Step 2: Open Login page
	            driver.get("https://paperrealm-frontend.onrender.com/");
	            driver.findElement(By.className("login-btn")).click();
	            Thread.sleep(2000);

	            // 🔹 Step 3: Locate Email input field & Login button
	            WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));
	            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

	            // 🔹 Step 4: Enter invalid email format
	            String invalidEmail = "abc@xyz@com";
	            emailField.clear();
	            emailField.sendKeys(invalidEmail);
	            Thread.sleep(1000);

	            // 🔹 Step 5: Click Login button to trigger HTML5 validation
	            loginButton.click();
	            Thread.sleep(1000);

	            // 🔹 Step 6: Fetch HTML5 validation message
	            String validationMessage = emailField.getAttribute("validationMessage");

	            if (validationMessage != null && !validationMessage.isEmpty()) {
	                System.out.println("Field rejected invalid email format. Validation message: " + validationMessage);
	            } else {
	                System.out.println("No validation message displayed for invalid pasted email input.");
	                captureScreenshot("TC006_InvalidEmail_NoValidation");
	            }

	        } catch (Exception e) {
	            System.out.println("Exception occurred during TC006 execution: " + e.getMessage());
	            captureScreenshot("TC006_Exception");

	        } finally {
	            // 🔹 Step 7: Close Browser
	            closeBrowser();
	        }
	    }
	}


