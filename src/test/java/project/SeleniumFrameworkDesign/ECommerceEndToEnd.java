package project.SeleniumFrameworkDesign;

import java.time.Duration;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ECommerceEndToEnd {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		try {
			driver.get("https://rahulshettyacademy.com/client");

			// Login
			driver.findElement(By.id("userEmail")).sendKeys("rubalgpt@yahoo.com");
			driver.findElement(By.id("userPassword")).sendKeys("Abcde1234");
			driver.findElement(By.id("login")).click();

			// Products to add
			List<String> productsToBuy = Arrays.asList("ADIDAS ORIGINAL", "ZARA COAT 3");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

			// Add products
			for (String name : productsToBuy) {
				WebElement prod = null;
				long endTime = System.currentTimeMillis() + 5000; // 5 sec max wait
				while (System.currentTimeMillis() < endTime) {
					List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
					prod = products.stream()
							.filter(p -> p.findElement(By.cssSelector("b"))
							.getText().trim().equalsIgnoreCase(name))
							.findFirst()
							.orElse(null);
					if (prod != null)
						break;
					Thread.sleep(2000);
				}
				if (prod != null) {
					prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
				}
			}

			// Go to cart and checkout
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']"))).click();
			List<String> cartItems = driver.findElements(By.cssSelector(".cartSection h3")).stream()
					.map(WebElement::getText).collect(Collectors.toList());
			System.out.println(cartItems.containsAll(productsToBuy) ? "All products in cart ✅" : "Missing items ❌");

			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button"))).click();

			// Select country
			driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("Canada");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results button.ta-item")))
					.click();
			driver.findElement(By.cssSelector(".action__submit")).click();

			// Confirmation
			String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")))
					.getText();
			System.out.println("Order Confirmation: " + msg);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}
}