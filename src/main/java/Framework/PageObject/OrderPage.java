package Framework.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Abstractcomponents.AbstractComponents;

public class OrderPage extends AbstractComponents{
	
	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}


	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> order_products ;
	
	
	public boolean verifyOrderDisplay(String productName )
	{
		boolean match = order_products.stream().anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	
	
	
	

}
