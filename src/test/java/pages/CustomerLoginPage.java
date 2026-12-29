package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class CustomerLoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/form/div/label")
    WebElement YourNameTitle;

    @FindBy(id = "userSelect")
    WebElement CustomerDropdown;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/form/button")
    WebElement LoginButton;

    public CustomerLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isCustomerLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(YourNameTitle)).isDisplayed();
    }
    public void selectCustomer(String customerName) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(CustomerDropdown)));
        select.selectByVisibleText(customerName);
    }
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginButton)).click();
    }
}