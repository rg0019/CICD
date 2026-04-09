package project.stepDefinitions;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import Sec19_project.pageobjects.CartPage;
import Sec19_project.pageobjects.CheckoutPage;
import Sec19_project.pageobjects.LandingPage;
import Sec19_project.pageobjects.ProductCatalogue;
import Sec20_project.TestComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CheckoutPage checkoutPage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {

		landingPage = launchApplication();
		// code
	}

	@Given("Logged in with username {string} and password {string}")
	public void logged_in_username_and_password(String username, String password) {
		productCatalogue = landingPage.login(username, password);
	}

	@When("I add product {string} to Cart")
	public void i_add_product_to_cart(String productName) throws InterruptedException {

		productCatalogue.addProductToCart(productName);
	}

	@And("Checkout {string} and submit the order")
	public void checkout_submit_order(String productName) {
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.VerifyingProductDisplay(productName);
		Assert.assertTrue(match);
		checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		checkoutPage.submitOrder();
	}

	@Then("{string} message is displayed on CheckOutPage")
	public void message_is_displayed_on_check_out_page(String expectedMessage) {

		String actualMessage = checkoutPage.getConfirmationMessage(); // create this method if not present

		Assert.assertEquals(actualMessage, expectedMessage);
		driver.quit();
	}
}
