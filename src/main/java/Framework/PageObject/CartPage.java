package Framework.PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Framework.Abstractcomponents.AbstractComponents;

public class CartPage extends AbstractComponents {

WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By itemscart = (By.cssSelector(".cartSection h3"));
	
	
	
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartitems;
	
	@FindBy(xpath = "//button[text() = 'Checkout']")
	WebElement checkoutbtn;
	
	
	
	
//	driver.findElement(By.xpath("//button[text() = 'Checkout']")).click();
	
	

	
	
	public List<WebElement> cartProducts()
	{
		waitforElement(itemscart);
		return cartitems;
		
	}
	
	public boolean verifycartproducts(String productName )
	{
		boolean match = cartitems.stream().anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public CheckoutPage CheckOut()
	{
		checkoutbtn.click();
		CheckoutPage checkoutpage = new CheckoutPage(driver);
		return checkoutpage;
	}
	
	
	
	
	
}
