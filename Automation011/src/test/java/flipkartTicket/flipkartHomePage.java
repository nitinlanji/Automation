package flipkartTicket;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class flipkartHomePage {
	
	@FindBy (xpath = "//a[@ aria-label='Flight Bookings']")
	private WebElement flightBooking;
	
	@FindBy (xpath = "//input[@ name='0-departcity']")
	private WebElement departCity;
	
	@FindBy (xpath = "//div//div//span[text()='Raipur']")
	private WebElement selectDepart;
	
	@FindBy (xpath = "//input[@ name='0-arrivalcity']")
	private WebElement arrivalCity;
	
	@FindBy (xpath = "(//span[text()='Goa'])[1]")
	private WebElement selectArrival;
	
	@FindBy (xpath = "//input[@name='0-datefrom']")
	private WebElement departOn;
	
	@FindBy (xpath = "//div[text()='February 2026']")
	private WebElement departMonth;
	
	@FindBy (xpath = "(//tr//div//div[@class='Da2q1h'])[57]")
	private WebElement departDate;
	
	@FindBy (xpath = "//input[@name='0-travellerclasscount']")
	private WebElement travellerOpt;
	
	@FindBy (xpath = "//div[@class='AodA8l'][2][1]")
	private WebElement adultOpt;
	
	@FindBy (xpath = "//button [text()='Done']")
	private WebElement doneOpt;
	
	@FindBy (xpath = "//button[@class='dSM5Ub _ngpa3 KtnAdx']")
	private WebElement searchOpt;
	
	
	
	WebDriver driver;
	 Wait wait;
		
		public flipkartHomePage (WebDriver driver)
		{
			PageFactory.initElements(driver, this);
			this.driver = driver;	
		}
		
		public void flightBookingOpt() throws InterruptedException
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(flightBooking));
			Thread.sleep(5000);
			flightBooking.click();
		}
		
		public void departOpt (String from)
		{ WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(departCity));
			departCity.click();
			departCity.sendKeys(from);	
		}
		
		public void selectDepartOpt ()
		{   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(selectDepart));
			selectDepart.click();
		}
		
		public void arrivalOpt (String to)
		{
			 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
				wait.until(ExpectedConditions.elementToBeClickable(arrivalCity));
			arrivalCity.click();
			arrivalCity.sendKeys(to);
				
		}
	
		public void selectArrivaltOpt ()
		{   
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		    wait.until(ExpectedConditions.elementToBeClickable(selectArrival));
			selectArrival.click();
		}
		
		public void departSelectOpt () throws InterruptedException
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(departOn)).click();
			//Thread.sleep(5000);
			//departOn.click();
		}
	
		public void departMonthtOpt ()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		    wait.until(ExpectedConditions.elementToBeClickable(departMonth));
			departMonth.click();
		}
		
		public void departDatectOpt ()
		{
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(departDate));
			departDate.click();
		
		}
	
		public void traveller ()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(travellerOpt));
			travellerOpt.click();
		}
		
		public void adult ()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(adultOpt));
			adultOpt.click();
		}
		
		public void done ()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(doneOpt));
			doneOpt.click();
		}
		
		public void search ()
		{
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(searchOpt));
			searchOpt.click();
		}
		
		

}
