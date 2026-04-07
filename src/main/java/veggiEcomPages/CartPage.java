package veggiEcomPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartIcon = By.cssSelector("img[alt='Cart']");
    By proceedToCheckout = By.xpath("//button[text()='PROCEED TO CHECKOUT']");

    public void openCart() {
        driver.findElement(cartIcon).click();   // ✅ first open cart
    }

    public void clickProceedToCheckout() {
        driver.findElement(proceedToCheckout).click();  // ✅ then checkout
    }
}
