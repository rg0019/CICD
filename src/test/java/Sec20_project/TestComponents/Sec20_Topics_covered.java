package Sec20_project.TestComponents;

public class Sec20_Topics_covered {

	/*
	 * 1. BaseTest 2. Error Validation Test. 3. Generate Testng.xml by convert
	 * project to Testng, select base test, submit order and error validation 
	 * 
	 * 4. Order Page using Dependency methods in submimt order 
	 * 5. Rum Tests/Classes in Parallel and apply groups within 
	 * 5.1 Run submit order and error validation tests parallely, two browsers open together
	 * add in testng.xml file, <suite parallel ="tests" name ="Suite">
	 * 
	 * 6.	Run specific test only by grouping in creating new Testng.xml file in Test Suites
	 * under Project, not under main/java as below in Errorvalidationtestng file
	 * <groups>
		<run>
			<include name="ErrorHandling"></include>
		</run>
	</groups>
	
	 * Also, add @BeforeMethod(alwaysRun = true) to before method to run as well 
	 * while grouping tests
	 */
}
