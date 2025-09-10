package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import initialization.ConfigManager;
import initialization.DriverManager;
import pages.LoginPage;
import utilities.LoggerUtil;

public class LoginTest {

	@BeforeMethod
	public void initialSetup()
	{
		LoggerUtil.info("Setting up test....");
		DriverManager.getDriver().manage().window().maximize();
		DriverManager.getDriver().manage().deleteAllCookies();
	}
	
	@AfterMethod
	public void tearDown()
	{
		DriverManager.quitDriver();
		LoggerUtil.info("Finishing tests.");
	}
	
	@DataProvider(name = "validUsers")
	public Object[][] getValidUsers() {
	    return new Object[][] {
	        {"standard_user"},
	        {"performance_glitch_user"},
	        {"problem_user"},
	        {"visual_user"}
	    };
	}

	@Test(dataProvider = "validUsers", description = "Verifying with all valid usernames")
	public void loginIntoApplication(String user)
	{
		LoginPage loginPage = new LoginPage();
		loginPage.navigateToLoginPage();
		loginPage.login(user, ConfigManager.getProperty("valid.password"));
		
		WebElement productsHeader = DriverManager.getDriver().findElement(By.className("title"));
		Assert.assertEquals(productsHeader.getText(), "Products", "Login failed: Products header not found");
		LoggerUtil.info("Login successful for user: " + user);
	}
	
	@DataProvider(name = "invalidUsers")
	public Object[][] getInvalidUsers() {
	    return new Object[][] {
	        {"invalid_user"},
	        {"wrong_user"},
	        {"null"},
	        {"invalid123"}
	    };
	}
	@Test(dataProvider = "invalidUsers", description = "Verifying with invalid credentials")
	public void loginWithInvalidCredentials(String user) {
	    LoginPage loginPage = new LoginPage();
	    loginPage.navigateToLoginPage();
	    loginPage.login(user, ConfigManager.getProperty("invalid.password"));

	    WebElement errorMessage = DriverManager.getDriver().findElement(By.xpath("//h3[@data-test='error']"));
	    Assert.assertTrue(errorMessage.isDisplayed(), "Expected error message not displayed: " + user);
	    
		LoggerUtil.info("Login successful for user: " + user);
	}
}
