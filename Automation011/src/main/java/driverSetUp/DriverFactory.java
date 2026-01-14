package driverSetUp;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import config.ConfigReader;
import config.EnviromentConfig;

public class DriverFactory  {
	
	public static WebDriver driver;
	public static EnviromentConfig envConfig;
	
	public void setup () {
		envConfig = ConfigReader.getActiveEniroment();
		
		if (envConfig.getBrowserName().equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		if (envConfig.getBrowserName().equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		if (envConfig.getBrowserName().equals("edge"))
		{
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
		
		System.out.println("Url : " + envConfig.getBrowserUrl());
		driver.get(envConfig.getBrowserUrl());
		}
	public void tearDown() {
		if (driver!= null)
			driver.quit();
	}

}
