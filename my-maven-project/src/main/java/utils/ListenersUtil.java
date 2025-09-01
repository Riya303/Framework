package utils;
import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.Status;


public class ListenersUtil implements ITestListener, IRetryAnalyzer {
    private int retryCount = 0;
    private static final int maxRetryCount = 2;
    

     @Override
    public void onTestFailure(ITestResult result) {
       
        System.out.println("Scenario check onTestFailure listener failed: " + Status.FAIL);
        
    }

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
             System.out.println("Scenario check listener failed: " + Status.FAIL);
             retryCount++;
             return true; // Retry the test
        }
        return false; // No more retries
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("==== TEST SUITE STARTED: " + context.getName() + " ====");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("==== TEST SUITE FINISHED: " + context.getName() + " ====");
    }
    
}
