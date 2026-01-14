package flipkart;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class FlipkartHomePage {
	
	@FindBy (xpath = "//input[@ class='lNPl8b']")
	private WebElement searchBox ;
	
	@FindBy (xpath = "//div [ text ()='Apple iPhone 17 Pro Max (Silver, 256 GB)']" )
	private String selectProduct ;
	
	@FindBy (xpath= "//button[@type='submit']")
	private WebElement submitButton;
	
	public WebDriver driver;
	
	public FlipkartHomePage (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	public void textBox (String product)
	{
		searchBox.sendKeys(product);
	}
	
	public void selectOption ()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement element = wait.until(
//	    ExpectedConditions.visibilityOfElementLocated(By.xpath(searchBox)));
		
		
		
	}
	
	public void button ()
	{
		submitButton.click();
		driver.getTitle();
	}
	
//	@Test
//	public void text () {
//		String actualProduct = "I phone 17 max pro 256 GB";
//		String exptProduct = "I phone 17 max pro 256 GB";
		
//		System.out.println("Product Name Is");
//		Assert.assertEquals(exptProduct, actualProduct,"Product Name is not Correct");
		
//	} 

	
	

}
