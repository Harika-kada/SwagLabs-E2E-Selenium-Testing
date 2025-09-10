package pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage extends BasePage {

	@FindBy(xpath = "(//button[contains(text(),'Add to cart')])[1]")
	private WebElement firstItemAddToCartButton;

	@FindBy(xpath = "//div[@id='shopping_cart_container']//span")
	private WebElement cartHighlighter;

	public ProductsPage() {
		super();
		PageFactory.initElements(driver, this);
	}

	public void addFirstProductToCart() {
		click(firstItemAddToCartButton, "First Item Add To Cart Button");
	}

	public boolean verifyOneItemAddedToCart() {
//		if (getText(cartHighlighter, "Cart highlighter icon").equals("1")
//				&& cartHighlighter.getCssValue("background-color").equalsIgnoreCase("#ff253a")) {
//			return true;
//		} else {
//			return false;
//		}
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 wait.until(ExpectedConditions.visibilityOf(cartHighlighter));
		 wait.until(ExpectedConditions.textToBePresentInElement(cartHighlighter, "1"));

		 String actualText = getText(cartHighlighter, "Cart highlighter icon");
		 System.out.println("Cart count: " + actualText); 

		 return actualText.equals("1");
	}
}
