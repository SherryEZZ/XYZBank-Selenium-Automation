package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[1]/strong")
    WebElement BankTitle;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/div[1]/button")
    WebElement CustomerLoginButton;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/div[2]/button")
    WebElement BankManagerLoginButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isHomePageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(BankTitle)).isDisplayed();
    }
    public void clickCustomerLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(CustomerLoginButton)).click();
    }
    public void clickBankManagerLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(BankManagerLoginButton)).click();
    }
}