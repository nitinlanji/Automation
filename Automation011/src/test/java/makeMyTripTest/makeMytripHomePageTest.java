package makeMyTripTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import makeMyTrip.makeMyTripHomePage;

public class makeMytripHomePageTest {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com");
		driver.manage().window().maximize();
		makeMyTripHomePage homePage = new makeMyTripHomePage (driver);
    	homePage.Close2();
		homePage.Loginpop();
 //     homePage.Close2();
        homePage.offPop();
		homePage.flight();
		homePage.way();
		homePage.selectFromCity();
		homePage.from("Pune");
		homePage.selectToCity();
		homePage.to("Bengaluru");
		homePage.month();
		homePage.day();
		homePage.travellerOps();
		homePage.adult();
		homePage.search();
		
		
		
	}

}
