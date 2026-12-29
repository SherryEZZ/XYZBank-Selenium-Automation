package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class BankManagerPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/button[1]")
    WebElement AddCustomerButton;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/button[2]")
    WebElement OpenAccountButton;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/button[3]")
    WebElement CustomersButton;

    public BankManagerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickAddCustomerButton() {
        wait.until(ExpectedConditions.elementToBeClickable(AddCustomerButton)).click();
    }
    public void clickOpenAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(OpenAccountButton)).click();
    }
    public void clickCustomersButton() {
        wait.until(ExpectedConditions.elementToBeClickable(CustomersButton)).click();
    }
}