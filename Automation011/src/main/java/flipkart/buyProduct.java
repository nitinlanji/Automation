package flipkart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class buyProduct {
	@FindBy (xpath = "//div[text()='Apple iPhone 17 Pro Max (Silver, 256 GB)']")
	private WebElement Iphone;
	
 WebDriver driver;
	
	public buyProduct (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	public void switchToproduct() 
	{
		for (String window : driver.getWindowHandles())
			
		{
			driver.switchTo().window(window);
		}
	}

}
