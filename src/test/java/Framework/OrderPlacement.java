package Framework;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Framework.PageObject.CartPage;
import Framework.PageObject.CheckoutPage;
import Framework.PageObject.LoginPage;
import Framework.PageObject.OrderPage;
import Framework.PageObject.ProductsCatalouges;
import Testcomponents.BaseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPlacement extends BaseTest{

		String productname = "ADIDAS ORIGINAL";
		
		@Test(dataProvider = "getData", groups = {"purchase"})
		public void SubmitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		
		// Login to APP and get products list
		ProductsCatalouges productscatalouges = landingpage.Login(input.get("email"), input.get("password"));
		
		productscatalouges.GetProducts();
		
		productscatalouges.GetProductName(input.get("product"));
		
		// Adding required products to cart and asserting added products
		
		productscatalouges.addToCart(input.get("product"));
		
		
		
		CartPage cartpage =  productscatalouges.Cart();
		
		
		
		boolean match = cartpage.verifycartproducts(input.get("product"));
		
		Assert.assertTrue(match);
		// checking out and selecting country and placing order
		CheckoutPage checkoutpage = cartpage.CheckOut();
		checkoutpage.selectCountry();
		String confirmationMesg = checkoutpage.SubmitOrder();
		// Asserting successful order message 
		Assert.assertTrue(confirmationMesg.equalsIgnoreCase("Thankyou for the order."));
		
		}
		
		
		
//		@Test(dependsOnMethods= {"SubmitOrder"})
//		public void Orders()
//		{
//			
//			ProductsCatalouges productscatalouges = landingpage.Login("arakeric2@gmail.com", "Test@123");
//			OrderPage orderpage = productscatalouges.orderNaviagte();
//			Assert.assertTrue(orderpage.verifyOrderDisplay(productname));
//			
//			}
		
		
		
	
		
		
		
		
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
//			HashMap<String,String> map = new HashMap<String,String>();
//			map.put("email", "arakeric2@gmail.com");
//			map.put("password", "Test@123");
//			map.put("product", "ZARA COAT 3");
//			
//			HashMap<String,String> map1 = new HashMap<String,String>();
//			map1.put("email", "arakeric3@gmail.com");
//			map1.put("password", "Test@321");
//			map1.put("product", "ADIDAS ORIGINAL");
			
			List<HashMap<String , String>> data =  GetJsonDatatoMap(System.getProperty("user.dir") + "//src//test//java//Framework//Data//Orderplacement.json");
			return new Object[][] {{data.get(0)},{data.get(1)}};
		}
		
		
		
}


