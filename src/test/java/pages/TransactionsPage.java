package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.List;

public class TransactionsPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/table")
    WebElement TransactionsTable;

    @FindBy(xpath = "//table/tbody/tr")
    List<WebElement> TransactionRows;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[1]/button[1]")
    WebElement BackButton;

    public TransactionsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isTransactionDisplayed(String amount, String type) {

        return wait.until(d -> {

            for (WebElement row : TransactionRows) {

                List<WebElement> cells = row.findElements(By.tagName("td"));

                if (cells.size() >= 3) {

                    String actualAmount = cells.get(1).getText().trim();
                    String actualType = cells.get(2).getText().trim();

                    if (actualAmount.equals(amount) &&
                            actualType.equals(type)) {
                        return true;
                    }
                }
            }

            return false;
        });
    }    public void clickBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(BackButton)).click();
    }
    public boolean isTransactionsPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(TransactionsTable)).isDisplayed();
    }
    public boolean hasTransactions() {
        return !TransactionRows.isEmpty();
    }
}