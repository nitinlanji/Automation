package flipkartTicket;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class flipkartBookFlight {
	
	@FindBy (xpath = "//span[text()='6E-885' and 'Book']")
	private WebElement book;
	
	@FindBy (xpath = "(//div[@class='rGqVRO'])[10]")
	private WebElement flight;
	
	@FindBy (xpath = "//div//label//span[text()='Enter Email/Mobile number']")
	private WebElement enterMobile;
	
	@FindBy (xpath = "//button[text()='Request OTP']")
	private WebElement reqOTP;
	
	
	
	
	
	WebDriver driver;
	 Wait wait;
		
		public flipkartBookFlight (WebDriver driver)
		{
			PageFactory.initElements(driver, this);
			this.driver = driver;	
		}
		
		public void bookOpt()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(book));
			book.click();
		}

		public void flightOpt()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(flight));
			flight.click();
		}
		
		public void enterDetails(String Mobile) throws InterruptedException
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(enterMobile));
			Thread.sleep(10000);
		//	this.enterMobile.click();
			this.enterMobile.sendKeys(Mobile);
			
		}
		
		public void reqOTPOpt()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(reqOTP));
			this.reqOTP.click();
		}
}
