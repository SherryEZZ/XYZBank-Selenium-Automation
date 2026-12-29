package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class OpenAccountPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "userSelect")
    WebElement CustomerDropdown;

    @FindBy(id = "currency")
    WebElement CurrencyDropdown;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/form/button")
    WebElement ProcessButton;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void selectCustomer(String customerName) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(CustomerDropdown)));
        select.selectByVisibleText(customerName);
    }
    public void selectCurrency(String currency) {
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOf(CurrencyDropdown))
        );
        select.selectByVisibleText(currency);
    }
    public void clickProcessButton() {
        wait.until(ExpectedConditions.elementToBeClickable(ProcessButton)).click();
    }
    public String getAlertMessageAndAccept() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String message = alert.getText();
        alert.accept();
        return message;
    }
}