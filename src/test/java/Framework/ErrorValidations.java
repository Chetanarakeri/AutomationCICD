package Framework;

import org.testng.annotations.Test;

import Testcomponents.Retry;

import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import Framework.PageObject.CartPage;
import Framework.PageObject.ProductsCatalouges;
import Testcomponents.BaseTest;

public class ErrorValidations extends BaseTest {
	
	
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void ValdiateLoginerror() {
		
		landingpage.Login("arakeric2@gmail.com", "Test@126");
		Assert.assertEquals("Incorrect email or password.", landingpage.GetError());
		
	}

	@Test
	public void productError() throws InterruptedException
	{
		String productName = "ADIDAS ORIGINAL";
		// Login to APP and get products list
		ProductsCatalouges productscatalouges = landingpage.Login("arakeric3@gmail.com", "Test@321");
		productscatalouges.GetProducts();
		productscatalouges.GetProductName(productName);
		// Adding required products to cart and asserting added products
		productscatalouges.addToCart(productName);
		CartPage cartpage =  productscatalouges.Cart();
		boolean match = cartpage.verifycartproducts("ADIDAS");
		Assert.assertFalse(match);
		
	}
}
