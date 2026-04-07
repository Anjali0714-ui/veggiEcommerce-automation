package veggiEcomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import veggiEcomPages.selectVeggiPage;
import veggiEcomPages.CartPage;

public class vegiEcomTest {

    WebDriver driver;
    selectVeggiPage veggi;
    CartPage cart;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

        veggi = new selectVeggiPage(driver);
        cart = new CartPage(driver);
    }

    @Test(priority = 1)
    public void selectProductsTest() {
        veggi.addProduct("Brocolli");
        veggi.addProduct("Cucumber");
    }

    @Test(priority = 2)
    public void cartFlowTest() {
        cart.openCart();
        cart.clickProceedToCheckout();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}