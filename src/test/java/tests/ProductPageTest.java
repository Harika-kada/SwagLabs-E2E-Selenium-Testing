package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import initialization.ConfigManager;
import initialization.DriverManager;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.LoggerUtil;

public class ProductPageTest {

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
	
	@Test(description = "Verifying if first item is added to cart")
	public void verifyAddtoCart()
	{
		LoginPage loginPage = new LoginPage();
	    loginPage.navigateToLoginPage();
	    loginPage.login("standard_user", ConfigManager.getProperty("valid.password"));

	    ProductsPage productsPage = new ProductsPage();
	    productsPage.addFirstProductToCart();
	    
	    Assert.assertTrue(productsPage.verifyOneItemAddedToCart(), "Add to Cart failed: Cart icon not updated");
	    LoggerUtil.info("Add to Cart functionality verified successfully.");
	}
}
