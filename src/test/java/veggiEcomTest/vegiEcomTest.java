package veggiEcomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import veggiEcomPages.selectVeggiPage;

public class vegiEcomTest {
	
	 @Test
	    public void testAddToCart() throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	        driver.manage().window().maximize();

	        selectVeggiPage page = new selectVeggiPage(driver);

	        // Single product
	        page.addProduct("Brocolli");

	        // Multiple products
	        String[] items = {"Cucumber", "Beetroot"};
	        page.addMultipleProducts(items);
	        Thread.sleep(2000);

	        // Search + add
	        page.searchProduct("Tomato");
	        Thread.sleep(2000);
	        page.addProduct("Tomato");

	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


