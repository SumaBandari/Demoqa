package com.demoqa.tests.tests;

import com.demoqa.tests.base.BaseTest;
import com.demoqa.tests.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        String filePath = "src/test/resources/TestExce.xlsx";
        return getExcelData(filePath, "Login");
    }
	
	@Test(dataProvider = "loginData")
    public void testLoginFromExcel(String username, String password) {
        driver.get("https://demoqa.com/login");
 //chnges done
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        takeScreenshot("Login_" + username);
//Testing Jenkins
        //modified
        Assert.assertTrue(loginPage.isLogoutVisible(),
                "Login failed for user: " + username);
    }
	
    @Test
    public void testLoginSuccess() {
        driver.get(config.getProperty("baseUrl1"));
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(config.getProperty("username1"), config.getProperty("password1"));
        
        takeScreenshot("HomePage_AfterLogin");
        
        Assert.assertTrue(loginPage.isLogoutVisible(), "Login failed - logout not visible.");
    }
}