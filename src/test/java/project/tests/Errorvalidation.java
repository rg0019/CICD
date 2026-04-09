package project.tests;

//Section 20 BaseTest and Error Validation Test
import java.io.IOException;
import Sec20_project.TestComponents.Retry;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import Sec20_project.TestComponents.BaseTest;

public class Errorvalidation extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void LoginError() throws IOException, InterruptedException {

		// wrong password to fail login
		landingPage.login("rubalgpt@yahoo.com", "Abcde");

		// Verify the error message
		String expectedError = "Incorrect email or password."; // update as per your app
		String actualError = landingPage.getErrorMessage();

		AssertJUnit.assertEquals(actualError, expectedError, "Error message did not match!");
		driver.quit();

	}
}
