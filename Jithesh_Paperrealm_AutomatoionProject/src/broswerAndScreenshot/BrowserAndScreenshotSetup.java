package broswerAndScreenshot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;
import java.util.Date;

public class BrowserAndScreenshotSetup {

    protected WebDriver driver;

    // 🔹 Initialize Microsoft Edge Browser
    public void initializeEdgeBrowser() {
        System.out.println("Initializing Microsoft Edge Browser...");
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\ASUS\\eclipse-workspace\\Jithesh_Paperrealm_AutomatoionProject\\Driver\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("✅ Edge Browser launched successfully.");
    }

    // 🔹 Capture Screenshot with timestamp
    public void captureScreenshot(String testCaseName) throws InterruptedException {
        try {
        	 Thread.sleep(3000);
            Date d = new Date();
            String fileName = testCaseName + "_" + d.toString().replace(":", "_").replace(" ", "_") + ".png";
            TakesScreenshot ts = (TakesScreenshot) driver;
            File temp = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("./errorShots/" + fileName);
            dest.getParentFile().mkdirs(); // ensure folder exists
            FileHandler.copy(temp, dest);
            System.out.println("Screenshot captured: " + dest.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
    }

    // 🔹 Close Browser
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed successfully.");
        }
    }
}
