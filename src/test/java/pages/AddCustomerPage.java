package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Alert;

import java.time.Duration;

public class AddCustomerPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/form/div[1]/input")
    WebElement FirstNameInput;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/form/div[2]/input")
    WebElement LastNameInput;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/form/div[3]/input")
    WebElement PostCodeInput;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/form/button")
    WebElement AddCustomerButton;

    public AddCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(FirstNameInput)).sendKeys(firstName);
    }
    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOf(LastNameInput)).sendKeys(lastName);
    }
    public void enterPostCode(String postCode) {
        wait.until(ExpectedConditions.visibilityOf(PostCodeInput)).sendKeys(postCode);
    }
    public void clickAddCustomerButton() {
        wait.until(ExpectedConditions.elementToBeClickable(AddCustomerButton)).click();
    }
    public String getAlertMessageAndAccept() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String message = alert.getText();
        alert.accept();
        return message;
    }
    public String getFirstNameValidationMessage() {
        return wait.until(
                ExpectedConditions.visibilityOf(FirstNameInput)).getDomProperty("validationMessage");
    }
}