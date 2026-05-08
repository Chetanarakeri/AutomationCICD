package StepDefinition;
import java.io.IOException;

import org.testng.Assert;

import Framework.PageObject.CartPage;
import Framework.PageObject.CheckoutPage;
import Framework.PageObject.LoginPage;
import Framework.PageObject.ProductsCatalouges;
import Testcomponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
public class StepDefinition extends BaseTest{
	
	public LoginPage landngPgae;
	public ProductsCatalouges productscatalouges;
	public CheckoutPage checkoutpage;
	public String confirmationMesg;
	

	@Given("I landed on E-commerce page")
	public void I_landedon_Ecommerce_page() throws IOException{
		
	 landngPgae = launchApplication();
		
	}
	
	@Given("^Login to applicaton with (.+) and (.+)$")
	public void logintoApplication(String username, String password) {
		
		 productscatalouges = landingpage.Login(username,password);
		
		
	}
	
	@Given("^I will add (.+) to cart$")
	public void AddingproductoCart(String ProductName) throws InterruptedException {
		
		productscatalouges.GetProducts();
		productscatalouges.GetProductName(ProductName);
		// Adding required products to cart and asserting added products
		productscatalouges.addToCart(ProductName);
		
	}
	
	@Given("^checkout (.+) and submit order")
	public void CheckandSubmitorder(String ProductName) {
		
		CartPage cartpage =  productscatalouges.Cart();
		boolean match = cartpage.verifycartproducts(ProductName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.CheckOut();
		checkoutpage.selectCountry();
		confirmationMesg = checkoutpage.SubmitOrder();
		
	}
	
	@Then("{string} message is displayed on confirmation page")
	public void VerifyConfirmationmessage(String string) {
		
		Assert.assertTrue(confirmationMesg.equalsIgnoreCase(string));
		driver.close();
	}
	
	
	@Then("{string} message is displayed on Login page")
	public void ErrorValidate(String string) {
		
		Assert.assertEquals(string, landingpage.GetError());
		driver.close();
	}
	
	
	
	
	

}
