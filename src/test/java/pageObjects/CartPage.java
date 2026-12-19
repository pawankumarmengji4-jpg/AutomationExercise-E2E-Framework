package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//td[@class='cart_description']//a")
    List<WebElement> cartProducts;

    @FindBy(xpath = "//a[text()='Proceed To Checkout']")
    WebElement btnCheckout;

    public boolean isProductInCart(String productName) {
        for (WebElement p : cartProducts) {
            if (p.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }

    public int getCartCount() {
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(d -> cartProducts.size() > 0);
        } catch (Exception e) {
        	// Nothing appeared even after 10 seconds, cart is actually empty
        }
        return cartProducts.size();
    }
    
    public void clickProceedToCheckout() {
        btnCheckout.click();
    }
}