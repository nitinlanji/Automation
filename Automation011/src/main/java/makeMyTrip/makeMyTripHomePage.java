package makeMyTrip;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


public class makeMyTripHomePage {
	
	@FindBy(xpath = "//img[@alt='minimize']")
	private List<WebElement> minimizePopups;

	
	@FindBy (xpath = "//span[@class='commonModal__close']")
	private WebElement  loginClose;   
	
	@FindBy (xpath = "//img[@alt='minimize']")
	private WebElement  pop2;   
	
	@FindBy (xpath = "//li[@data-cy='menu_Flights']")
	private WebElement  flightOption;
	
	@FindBy (xpath = "//li[@data-cy='oneWayTrip']")
	private WebElement oneWay ;
	
	@FindBy (xpath = "//input[@id='fromCity']")
	private WebElement inputFrom ;
	
	@FindBy (xpath = "//li//p//span[text()='Pune']")
	private WebElement sourceCity ;
	
	@FindBy (xpath = "//input[@id='toCity']")
	private WebElement inputTo ;
	
	@FindBy (xpath = "//p[contains(text(),'Bengaluru')]")
	private WebElement destCity;
	
	@FindBy (xpath = "//div[text ()='January 2026']")
	private WebElement travelMonth;
	
	@FindBy (xpath = "(//p[text ()='24'])[1]")
	private WebElement travelDate;
	
	@FindBy (xpath = "//input[@id='travellers']")
	private WebElement traveller;
	
	@FindBy (xpath = "(//li[text()='2'])[1]")
	private WebElement adultTraveller;
	
	@FindBy (xpath = "//button[text ()='APPLY']")
	private WebElement apply;
	
 WebDriver driver;
 Wait wait;
	
	public makeMyTripHomePage (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver = driver;
		
	}
	public void closePopupIfPresent() throws TimeoutException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.elementToBeClickable(pop2)).click();
	}

	
	public void Loginpop () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginClose.click();
		
	}
	
	public void Close2() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		pop2.click();
	}
	
	

	
	public void offPop ()
	{
		Actions act = new Actions (driver);
		act.moveByOffset(0, 10).click().perform();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
		
	
	public void flight () {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		flightOption.click();
	}
	
	public void way () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		oneWay.click();
	}
	
	public void selectFromCity() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    inputFrom.click(); 
	
  
	}

	
	public void from (String from) {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(sourceCity));
		
		inputFrom.sendKeys(from);
		sourceCity.click();
		
	}
	
	public void selectToCity()  {
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(inputTo));
		inputTo.click();
		
		
	}
	
	public void to (String to) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		inputTo.sendKeys(to);
		destCity.click();
		
	}
	
	public void month() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		travelMonth.click();
	}
	
	public void day () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		travelDate.click();
	}
	
	public void travellerOps () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		traveller.click();
		
	}
	
	public void adult () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		adultTraveller.click();	
	}
	
	public void search () {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		apply.click();
		
	}
	
	

}
