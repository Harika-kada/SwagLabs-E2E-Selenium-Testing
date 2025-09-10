package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import initialization.ConfigManager;
import utilities.LoggerUtil;

public class LoginPage extends BasePage {
	
	@FindBy(id = "user-name")
	private WebElement username;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(id = "login-button")
	private WebElement loginButton;

	public LoginPage() {
		super();
		PageFactory.initElements(driver, this);
	}

	public void navigateToLoginPage() {
		driver.get(ConfigManager.getBaseUrl("base_url"));
		LoggerUtil.info("Navigate to website url " + ConfigManager.getBaseUrl("base_url"));
	}

	private boolean isUsernameValid(String usernameValue) {
	    if (usernameValue == null || usernameValue.trim().isEmpty()) {
	        LoggerUtil.error("Username is empty");
	        return false;
	    }
	    if (usernameValue.length() < 5) {
	        LoggerUtil.error("Username must be at least 5 characters");
	        return false;
	    }
	    if (!usernameValue.matches("^[a-zA-Z0-9._-]+$")) {
	        LoggerUtil.error("Username contains invalid characters");
	        return false;
	    }
	    return true;
	}
	
	public void login(String inputUsername, String inuputPassword) {
//		type(username, ConfigManager.getProperty("valid.username"), "UserName");
//		type(password, ConfigManager.getProperty("valid.password"), "Password");
//		click(loginButton, "Login Button");
		
//		String InputUsername = ConfigManager.getProperty("valid.username");
//		String InuputPassword = ConfigManager.getProperty("valid.password");
		
		if(!isUsernameValid(inputUsername))
		{
			LoggerUtil.error("invalid username");
	        return;
		}

	    type(username, inputUsername, "UserName");
	    type(password, inuputPassword, "Password");
	    click(loginButton, "Login Button");
	}
}
