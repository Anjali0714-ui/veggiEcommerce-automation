package veggiEcommerceBase;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class veggiEcomBase {
	
	public WebDriver driver;
	//System.setProperty();
	
	@BeforeMethod
	
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

	}
	@AfterMethod
	public void tearDown()
	{
		
		driver.close();
	}
}
