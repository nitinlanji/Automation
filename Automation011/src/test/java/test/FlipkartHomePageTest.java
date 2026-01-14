package test;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import flipkart.FlipkartHomePage;
import flipkart.buyProduct;

public class FlipkartHomePageTest {
	



		public static void main(String[] args) {
			
			WebDriver driver =new ChromeDriver();
			driver.get ("https://www.flipkart.com/");
			driver.manage().window().maximize();
			FlipkartHomePage homePage = new FlipkartHomePage(driver);
			homePage.textBox("I phone 17 max pro 256 GB");
			homePage.selectOption();
			homePage.button();
			
			buyProduct product  = new buyProduct (driver);
			product.switchToproduct();
			
			
			
			
			
			
			
			
	

		
			
		
			
			
		
		}
}
	

