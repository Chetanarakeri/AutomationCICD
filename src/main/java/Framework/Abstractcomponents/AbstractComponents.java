package Framework.Abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Framework.PageObject.CartPage;
import Framework.PageObject.OrderPage;

public class AbstractComponents {
	
	WebDriver driver;
	
	
	public AbstractComponents(WebDriver driver) {
		
		this.driver = driver;
	}
	
	@FindBy(xpath = "//button[@routerlink = '/dashboard/cart']")
	
	WebElement cartBtn;
	
	
	@FindBy(xpath = "//button[@routerlink = '/dashboard/myorders']")
	
	WebElement OrderBtn;
	
	
	

	public void waitforElement(By findBy)
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		}
	
	
	
	public void waitforWebelementToAppear(WebElement findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	
	
	public void waitforElementdisappear(WebElement ele) throws InterruptedException
	{
		Thread.sleep(2000); // intentional due to purposeful APP implementation
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	
	
	public CartPage Cart()
	{
		cartBtn.click();
		CartPage cartpage = new CartPage(driver);
		return cartpage;
	}
	
	public OrderPage orderNaviagte()
	{
		
		OrderBtn.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
		
	}

	
}
