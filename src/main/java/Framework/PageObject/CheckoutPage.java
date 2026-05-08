package Framework.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Framework.Abstractcomponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{

	
	WebDriver driver ;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		}
	
	
	
	@FindBy(xpath = "//input[@placeholder = 'Select Country']")
	WebElement country;
	
	@FindBy(xpath = "(//button[contains(@class,'ta-item')]) [2]")
	WebElement select;
	
	@FindBy(css = ".action__submit")
	WebElement submitbtn;
	
	@FindBy(css = ".hero-primary")
	WebElement ConfirmText;
	
	
	
	By results = (By.cssSelector(".ta-results"));
	
	By text = (By.cssSelector(".hero-primary"));
	
	
	
	
	public void selectCountry()
	{
		
		
		Actions a = new Actions(driver);
		
		a.sendKeys(country,"India").build().perform();
		
		
		waitforElement(results);
		
		select.click();
		
		
	}
	
	public String SubmitOrder()
	{

		submitbtn.click();
		
		
		waitforElement(text);
		
		return ConfirmText.getText();
		
	}
	
	
	
	
	
	
	
	

}
