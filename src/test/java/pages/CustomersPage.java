package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class CustomersPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/form/div/div/input")
    WebElement SearchInput;

    @FindBy(xpath = "/html/body/div/div/div[2]/div/div[2]/div/div/table")
    WebElement CustomersTable;

    @FindBy(xpath = "//table/tbody/tr")
    List<WebElement> CustomerRows;

    public CustomersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void searchCustomer(String customerName) {
        wait.until(ExpectedConditions.visibilityOf(SearchInput)).clear();
        SearchInput.sendKeys(customerName);
    }
    public boolean isCustomersPageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOf(CustomersTable)
        ).isDisplayed();
    }
    public boolean isCustomerDisplayed(String firstName, String lastName) {

        return wait.until(d -> {

            for (WebElement row : CustomerRows) {

                List<WebElement> cells = row.findElements(By.tagName("td"));

                if (cells.size() >= 2) {

                    String actualFirstName = cells.get(0).getText().trim();
                    String actualLastName = cells.get(1).getText().trim();

                    if (actualFirstName.equals(firstName) &&
                            actualLastName.equals(lastName)) {
                        return true;
                    }
                }
            }

            return false;
        });
    }
    public boolean isCustomersTableEmpty() {
        return wait.until(d -> CustomerRows.isEmpty());
    }
    public void deleteCustomer(String firstName, String lastName) {

        WebElement deleteButton = wait.until(d -> {

            for (WebElement row : CustomerRows) {

                List<WebElement> cells = row.findElements(By.tagName("td"));

                if (cells.size() >= 5) {

                    String actualFirstName = cells.get(0).getText().trim();
                    String actualLastName = cells.get(1).getText().trim();

                    if (actualFirstName.equals(firstName) &&
                            actualLastName.equals(lastName)) {

                        return row.findElement(By.tagName("button"));
                    }
                }
            }

            return null;
        });

        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
    }
}