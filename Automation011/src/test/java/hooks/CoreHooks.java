package hooks;

import org.openqa.selenium.WebDriver;

import driverSetUp.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CoreHooks extends DriverFactory {
	private WebDriver driver;
	
	@Before
	public void beforeScanerio () {
		setup();
		driver = DriverFactory.driver;
	}
	
	@After
	public void afterScanerio () {
		tearDown();
	}
	
	

}
