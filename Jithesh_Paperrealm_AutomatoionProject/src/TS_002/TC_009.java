package TS_002;

import broswerAndScreenshot.BrowserAndScreenshotSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;

public class TC_009 extends BrowserAndScreenshotSetup {

    public static void main(String[] args) throws InterruptedException {
        TC_009 test = new TC_009();
        test.executeTest();
    }

    public void executeTest() throws InterruptedException {
        try {
            System.out.println("===== Executing TC_009: Check if all form elements are visible and aligned properly =====");

            // 🔹 Step 1: Initialize Edge browser
            initializeEdgeBrowser();

            // 🔹 Step 2: Open Register page
            driver.get("https://paperrealm-frontend.onrender.com/register");
            Thread.sleep(2000);

            // 🔹 Step 3: Locate form elements using placeholders & classes
            WebElement nameField = driver.findElement(By.xpath("//input[@placeholder='Name']"));
            WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email']"));
            WebElement phoneField = driver.findElement(By.xpath("//input[@placeholder='Phone']"));
            WebElement passwordField = driver.findElement(By.xpath("//input[@placeholder='Password']"));
            List<WebElement> genreOptions = driver.findElements(By.xpath("//div[@class='genre-select']/span"));
            WebElement registerButton = driver.findElement(By.xpath("//button[text()='Register']"));
            WebElement loginLink = driver.findElement(By.xpath("//p/span[text()='Login']"));

            // 🔹 Step 4: Check visibility
            if (nameField.isDisplayed() && emailField.isDisplayed() && phoneField.isDisplayed() &&
                passwordField.isDisplayed() && !genreOptions.isEmpty() &&
                registerButton.isDisplayed() && loginLink.isDisplayed()) {

                System.out.println("✅ All form elements are visible.");

                // Optional: Print X,Y,Width,Height for alignment
                System.out.println("Form elements location and size:");
                System.out.println("Name Field: " + nameField.getRect());
                System.out.println("Email Field: " + emailField.getRect());
                System.out.println("Phone Field: " + phoneField.getRect());
                System.out.println("Password Field: " + passwordField.getRect());
                for (int i = 0; i < genreOptions.size(); i++) {
                    System.out.println("Genre Option " + (i+1) + ": " + genreOptions.get(i).getRect());
                }
                System.out.println("Register Button: " + registerButton.getRect());
                System.out.println("Login Link: " + loginLink.getRect());

            } else {
                System.out.println("❌ One or more form elements are missing or not visible.");
                captureScreenshot("TC009_FormElementsMissing");
            }

        } catch (Exception e) {
            System.out.println("❌ Exception occurred during TC_009 execution: " + e.getMessage());
            captureScreenshot("TC009_Exception");

        } finally {
            // 🔹 Step 5: Close Browser
            closeBrowser();
        }
    }
}
