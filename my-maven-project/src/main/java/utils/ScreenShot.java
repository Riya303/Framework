package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import base.DriverFactory;

public class ScreenShot {
    
        WebDriver driver = DriverFactory.getDriver();
        
        public static byte[] captureScreenshotBytes(WebDriver driver) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }

        public static String captureScreenshotBase64(WebDriver driver) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        }
       
       public static void attachScreenshotToExtent(ExtentTest test, WebDriver driver) {
                try {
                    String base64 = captureScreenshotBase64(driver);
                    test.addScreenCaptureFromBase64String(base64, "Screenshot");
            } catch (Exception e) {
                    test.warning("Screenshot failed to attach: " + e.getMessage());
            }
}

       
    
}
    

