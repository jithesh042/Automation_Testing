package TS_001;

	import broswerAndScreenshot.BrowserAndScreenshotSetup;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;

public class TC_008 extends BrowserAndScreenshotSetup {
	

	    public static void main(String[] args) throws InterruptedException {
	        TC_008 test = new TC_008();
	        test.executeTest();
	    }

	    public void executeTest() throws InterruptedException {
	        try {
	            System.out.println("===== Executing TC_008: Enter more than 20 characters in Password field =====");

	            // 🔹 Step 1: Initialize Edge browser
	            initializeEdgeBrowser();

	            // 🔹 Step 2: Open Login page
	            driver.get("https://paperrealm-frontend.onrender.com/"); // Replace with actual URL
	            driver.findElement(By.className("login-btn")).click();
	            Thread.sleep(2000);

	            // 🔹 Step 3: Locate Password input field & Login button
	            WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));
	            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

	            // 🔹 Step 4: Enter password with more than 20 characters
	            String longPassword = "testabcdefhhijklmnopqrstuvwxyz"; // 26 chars
	            passwordField.clear();
	            passwordField.sendKeys(longPassword);
	            Thread.sleep(1000);

	            // 🔹 Step 5: Submit form
	            loginButton.click();
	            Thread.sleep(1000);

	            // 🔹 Step 6: Validate password length and error message
	            String enteredValue = passwordField.getAttribute("value");
	            WebElement passwordErrorElement = driver.findElement(By.id("passwordError")); // Replace with actual error locator

	            if (enteredValue.length() > 20) {
	                System.out.println("No validation message appeared. System allowed more than 20 characters.");
	                captureScreenshot("TC008_ExceedPasswordLength");
	            } else if (passwordErrorElement != null && !passwordErrorElement.getText().isEmpty()) {
	                System.out.println("Validation message displayed for long password: " + passwordErrorElement.getText());
	            } else {
	                System.out.println("Password length restricted properly or handled correctly.");
	            }

	        } catch (Exception e) {
	            System.out.println("Exception occurred during TC_008 execution: " + e.getMessage());
	            captureScreenshot("TC008_Exception");

	        } finally {
	            // 🔹 Step 7: Close Browser
	            closeBrowser();
	        }
	    }
	}

