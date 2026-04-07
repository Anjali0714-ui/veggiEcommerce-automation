package veggiEcomPages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class selectVeggiPage {

    WebDriver driver;
    WebDriverWait wait;

    public selectVeggiPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By productNames = By.cssSelector("h4.product-name");
    By searchVeggi = By.xpath("//input[@type='search']");
    By addToCart = By.xpath("//button[text()='ADD TO CART']");  // ✅ FIXED

    // Search Product
    public void searchProduct(String product) {
        driver.findElement(searchVeggi).clear();
        driver.findElement(searchVeggi).sendKeys(product);

        // ✅ Wait for products to load after search
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNames));
    }

    // 🛒 Add single product
    public void addProduct(String productName) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productNames));

        List<WebElement> products = driver.findElements(productNames);
        List<WebElement> buttons = driver.findElements(addToCart);

        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getText();

            if (name.toLowerCase().contains(productName.toLowerCase())) {
                buttons.get(i).click();
                break;
            }
        }
    }

    // 🛒 Add multiple products
    public void addMultipleProducts(String[] items) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productNames));

        List<WebElement> products = driver.findElements(productNames);
        List<WebElement> buttons = driver.findElements(addToCart);

        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getText();

            for (String item : items) {
                if (name.toLowerCase().contains(item.toLowerCase())) {
                    buttons.get(i).click();
                }
            }
        }
    }
}