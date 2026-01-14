package flipkartTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import flipkartTicket.flipkartBookFlight;
import flipkartTicket.flipkartHomePage;



public class flipkartHomePageTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		flipkartHomePage homePage = new flipkartHomePage(driver);
		homePage.flightBookingOpt();
		homePage.departOpt("Raip");
		homePage.selectDepartOpt();
		homePage.arrivalOpt("Goa");
		homePage.selectArrivaltOpt();
		homePage.departSelectOpt();
//		homePage.departMonthtOpt();
		homePage.departDatectOpt();
		homePage.traveller();
		homePage.adult();
		homePage.done();
		homePage.search();
		
		flipkartBookFlight bookFlight = new flipkartBookFlight (driver);
		bookFlight.bookOpt();
		bookFlight.flightOpt();
		bookFlight.enterDetails("9424914131");
		bookFlight.reqOTPOpt();
		
	
		
		
		
		
		
		
	}

}
