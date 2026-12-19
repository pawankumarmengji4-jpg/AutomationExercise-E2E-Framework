package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Place Order']")
    WebElement btnPlaceOrder;

    @FindBy(name = "name_on_card")
    WebElement txtNameOnCard;

    @FindBy(name = "card_number")
    WebElement txtCardNumber;

    @FindBy(name = "cvc")
    WebElement txtCvc;

    @FindBy(name = "expiry_month")
    WebElement txtExpiryMonth;

    @FindBy(name = "expiry_year")
    WebElement txtExpiryYear;

    @FindBy(id = "submit")
    WebElement btnPay;

    @FindBy(xpath = "//p[text()='Congratulations! Your order has been confirmed!']")
    WebElement lblOrderConfirmed;

    public void clickPlaceOrder() {
        btnPlaceOrder.click();
    }

    public void enterPaymentDetails() {
        txtNameOnCard.sendKeys("Test User");
        txtCardNumber.sendKeys("4111111111111111");
        txtCvc.sendKeys("123");
        txtExpiryMonth.sendKeys("12");
        txtExpiryYear.sendKeys("2030");

        // Normal click fails when an ad / overlay covers the button, so using JS click
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btnPay);
        js.executeScript("arguments[0].click();", btnPay);
    }

    public boolean isOrderConfirmed() {
        try {
            return lblOrderConfirmed.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}