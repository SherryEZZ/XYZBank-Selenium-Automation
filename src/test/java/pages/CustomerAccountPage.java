package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CustomerAccountPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/strong/span")
    WebElement CustomerName;

    @FindBy(xpath = "/html/body/div/div/div[1]/button[2]")
    WebElement LogoutButton;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/strong[2]")
    WebElement Balance;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[3]/button[2]")
    WebElement DepositTab;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[4]/div/form/div/input")
    WebElement AmountInput;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[4]/div/form/button")
    WebElement DepositButton;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[4]/div/span")
    WebElement DepositMessage;

    @FindBy(xpath = "//button[contains(normalize-space(),'Withdrawl')]")
    WebElement WithdrawTab;

    @FindBy(xpath = "//input[@ng-model='amount']")
    WebElement WithdrawAmountInput;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Withdraw']")
    WebElement WithdrawButton;

    @FindBy(xpath = "//span[@ng-show='message']")
    WebElement WithdrawMessage;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[3]/button[1]")
    WebElement TransactionsButton;

    public CustomerAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isCustomerAccountDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(CustomerName)).isDisplayed();
    }
    public String getCustomerName() {
        return wait.until(ExpectedConditions.visibilityOf(CustomerName)).getText().trim();
    }
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LogoutButton)).click();
    }
    public int getBalance() {
        return Integer.parseInt(wait.until(ExpectedConditions.visibilityOf(Balance)).getText().trim()
        );
    }
    public void clickDepositTab() {
        wait.until(ExpectedConditions.elementToBeClickable(DepositTab)).click();
    }
    public void enterDepositAmount(String amount) {
        wait.until(ExpectedConditions.visibilityOf(AmountInput)).clear();
        AmountInput.sendKeys(amount);
    }
    public void clickDepositButton() {
        wait.until(ExpectedConditions.elementToBeClickable(DepositButton)).click();
    }
    public String getDepositMessage() {
        return wait.until(ExpectedConditions.visibilityOf(DepositMessage)).getText().trim();
    }
    public void clickWithdrawTab() {
        wait.until(ExpectedConditions.elementToBeClickable(WithdrawTab)).click();
        wait.until(ExpectedConditions.visibilityOf(WithdrawButton));
    }
    public void enterWithdrawAmount(String amount) {
        wait.until(ExpectedConditions.visibilityOf(WithdrawAmountInput)).clear();
        WithdrawAmountInput.sendKeys(amount);
    }
    public void clickWithdrawButton() {
        wait.until(ExpectedConditions.elementToBeClickable(WithdrawButton)).click();
    }
    public String getWithdrawMessage(String expectedMessage) {
        wait.until(ExpectedConditions.textToBePresentInElement(
                WithdrawMessage, expectedMessage));
        return WithdrawMessage.getText().trim();
    }
    public void clickTransactionsButton() {
        wait.until(ExpectedConditions.elementToBeClickable(TransactionsButton)).click();
    }
}