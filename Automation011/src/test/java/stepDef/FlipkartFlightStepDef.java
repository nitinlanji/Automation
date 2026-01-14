package stepDef;






import driverSetUp.DriverFactory;
import flipkartTicket.flipkartBookFlight;
import flipkartTicket.flipkartHomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlipkartFlightStepDef extends DriverFactory {
	
//	private WebDriver driver;
    private flipkartHomePage homepage = new flipkartHomePage (driver);
	private flipkartBookFlight flight;
	
//	@Given ("User open the application")
//	public void open_the_application() {
//		driver = new ChromeDriver();
//		driver.get("https://www.flipkart.com/");
//	}
	
	@Given ("User click on Flight Bookings option")
	public void ClickOnFlightBooking() throws InterruptedException {
	//	 homepage = new flipkartHomePage (driver);
		homepage.flightBookingOpt();	
	}
	
	@When("User click and enter {string} in from city")
	public void enterDepartCity(String from){
		homepage.departOpt( from);
		
	}
	
	@And("User click on depart city")
	public void clickDepartCity() {
		homepage.selectDepartOpt();
	} 
	
	@And("User enter and click {string} in To city")
	public void enterArrivalCity(String to) throws InterruptedException {
		Thread.sleep(50000);
		homepage.arrivalOpt(to);
		
	}
	
	@And("User click on arrival city ")
	public void clickArrivaltCity() {
		homepage.selectArrivaltOpt();
	}
	
	@And("User select the travel date")
	public void selectDate() {
		homepage.departDatectOpt();
	}
	@And("User select 2 travellers as adult")
	public void selectTraveller() {
		homepage.traveller();
	}
	@And("User click Done button")
	public void ClickDone() {
		homepage.done();
	}
	@Then("User click Search button")
	public void ClickSearch() {
		homepage.search();
	}
	
	

}

