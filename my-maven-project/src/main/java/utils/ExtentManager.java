package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    
    public static ExtentReports extent;
    private static ThreadLocal<ExtentTest> scenarioThread = new ThreadLocal<>();
    public static ExtentReports getInstance(){
        if (extent == null){
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        }
        return extent;
    }

      public static void setScenario(ExtentTest test) {
        scenarioThread.set(test);
    }

    public static ExtentTest getScenario() {
        return scenarioThread.get();
    }

    public static void flush() {
        extent.flush();
    }
}
