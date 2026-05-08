package Framework.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Abstractcomponents.AbstractComponents;

public class LoginPage extends AbstractComponents {

	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	


	
	@FindBy(id = "userEmail")
	WebElement userEMail;
	
	@FindBy(id = "userPassword")
	WebElement password;
	
	
	@FindBy(id = "login")
	WebElement LoginBtn;
	
	@FindBy(css = "[class*='flyInOut']")
	WebElement errromessage;
	
	
	
	
	public void GetLoginPage()
	{
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	public ProductsCatalouges Login(String email , String UserPassword)
	{
		
		userEMail.sendKeys(email);
		password.sendKeys(UserPassword);
		LoginBtn.click();
		ProductsCatalouges productscatalouges = new ProductsCatalouges(driver);
		return productscatalouges;
		
	}
	
	public String GetError() {
		
		waitforWebelementToAppear(errromessage);
		return errromessage.getText();
		
		
	}
	
}
