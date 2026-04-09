package project.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Sec19_project.pageobjects.CartPage;
import Sec19_project.pageobjects.CheckoutPage;
import Sec19_project.pageobjects.LandingPage;
import Sec19_project.pageobjects.OrderPage;
import Sec19_project.pageobjects.ProductCatalogue;
import Sec20_project.TestComponents.BaseTest;
import junit.framework.Assert;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;

public class SubmitOrder extends BaseTest {
	String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException {
		// Products to add

		LandingPage landingPage = launchApplication();
		// Input email and password
		ProductCatalogue productCatalogue = landingPage.login(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));

		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.VerifyingProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		checkoutPage.submitOrder();
		String message = checkoutPage.getConfirmationMessage();
		System.out.println("Confirmation Message: " + message);
	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.login("rubalgpt@yahoo.com", "Abcde1234");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		/*
		 * HashMap<String, String> map = new HashMap<String, String>(); map.put("email",
		 * "rubalgpt@yahoo.com"); map.put("password", "Abcde1234"); map.put("product",
		 * "ZARA COAT 3");
		 * 
		 * HashMap<String, String> map1 = new HashMap<>(); map1.put("email",
		 * "rubalgpt@yahoo.com"); map1.put("password", "Abcde1234"); map1.put("product",
		 * "IPHONE 13 PRO");
		 */
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "/src/test/java/projectJSON/data/PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
}