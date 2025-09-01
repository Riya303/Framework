package testngTests;

import org.testng.Assert;
import org.testng.annotations.*;

import utils.ListenersUtil;

@Listeners({ListenersUtil.class})
public class LoginTestTestNG {
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"user1", "pass1", true},   // Expected pass
            {"user2", "wrongpass", false}, // Expected fail
            {"admin", "admin123", true}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean expectedResult) {
        System.out.println("🔹 Testing with Username: " + username + ", Password: " + password);

        // Dummy login logic (replace with real logic in automation)
        boolean actualResult = username.equals("user1") && password.equals("pass1")
                             || username.equals("admin") && password.equals("admin123");

        Assert.assertEquals(actualResult, expectedResult, "Login test failed for: " + username);
    }

    @Test
    public void clickOnLinks(){
        
    }

}
