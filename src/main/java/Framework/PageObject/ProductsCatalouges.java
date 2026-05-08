package Framework.PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Abstractcomponents.AbstractComponents;

public class ProductsCatalouges extends AbstractComponents {
	
	
	WebDriver driver;
	
	public ProductsCatalouges(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
//	List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css = ".mb-3")
	List<WebElement> products ;
	
	@FindBy(css = ".ng-animating")
	WebElement spinner ;
	
	By productele = (By.cssSelector(".mb-3"));
	By addtocart = (By.xpath(".//button[text() = ' Add To Cart']"));
	
	
	
	By tosteMessage = (By.id("toast-container"));
//	By tosteMessage1 = (By.id("toast-container"));
	
	
	public List<WebElement> GetProducts()
	
	{
		waitforElement(productele);
		
		return products;
	}
	
	public WebElement GetProductName(String productName)
	{
		
		WebElement items = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		
		return items;
	}
	
	public void addToCart(String productName) throws InterruptedException
	
	{
		WebElement items = GetProductName(productName);
		items.findElement(addtocart).click();
		waitforElement(tosteMessage);
		waitforElementdisappear(spinner);
	}
	
	
	
}
