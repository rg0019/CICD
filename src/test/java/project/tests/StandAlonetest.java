package project.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Sec19_project.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAlonetest {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");

		// Products to add
		String productnames = "ADIDAS ORIGINAL";

		// Input email and password
		driver.findElement(By.id("userEmail")).sendKeys("rubalgpt@yahoo.com");
		driver.findElement(By.id("userPassword")).sendKeys("Abcde1234");
		driver.findElement(By.id("login")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait for products to load
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		// Find desired product
		WebElement prod = products.stream()
				.filter(p -> p.findElement(By.cssSelector("b")).getText().equals(productnames)).findFirst()
				.orElse(null);

		// Add to cart
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// Wait for toast message
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// Wait for ng-animating (button animation) to disappear
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		// **Wait for spinner overlay to disappear before clicking cart**
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

		// Click Cart
		By cartButtonLocator = By.cssSelector("[routerlink*='cart']");
		
		// Wait until cart button is clickable
		WebElement cartButton = wait.until(ExpectedConditions.elementToBeClickable(cartButtonLocator));
		// Use JS click to avoid overlay issues
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartButton);
		//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

	}

}
