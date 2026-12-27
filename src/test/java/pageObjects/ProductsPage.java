package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='All Products']")
    WebElement lblAllProducts;

    @FindBy(xpath = "//div[@class='features_items']//div[@class='productinfo text-center']//p")
    List<WebElement> allProducts;

    @FindBy(id = "search_product")
    WebElement txtSearch;

    @FindBy(id = "submit_search")
    WebElement btnSearch;

    @FindBy(xpath = "//h2[text()='Searched Products']")
    WebElement lblSearchedProducts;

    @FindBy(xpath = "(//a[text()='Add to cart'])[1]")
    WebElement btnAddToCart;

    @FindBy(xpath = "//u[text()='View Cart']")
    WebElement btnViewCart;

    public boolean isAllProductsDisplayed() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(lblAllProducts)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchProduct(String productName) {
        txtSearch.clear();
        txtSearch.sendKeys(productName);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSearch);
    }

    public void addFirstProductToCart() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(btnAddToCart));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", btnAddToCart);
    }

    public void clickViewCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnViewCart));
        btnViewCart.click();
    }
    public boolean isSearchedProductsDisplayed() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(lblSearchedProducts)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductsCount() {
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfAllElements(allProducts)).size();
    }
}
