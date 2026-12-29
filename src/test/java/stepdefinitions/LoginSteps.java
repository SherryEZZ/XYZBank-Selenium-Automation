package stepdefinitions;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;
import pages.HomePage;
import pages.CustomerLoginPage;
import pages.CustomerAccountPage;

public class LoginSteps {
    WebDriver driver;
    HomePage homePage;
    CustomerLoginPage customerLoginPage;
    CustomerAccountPage customerAccountPage;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        customerLoginPage = new CustomerLoginPage(driver);
        customerAccountPage = new CustomerAccountPage(driver);
    }

    @Given("the user is on the bank home page")
    public void openHomePage() {
        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
        Assert.assertTrue(homePage.isHomePageDisplayed());
    }

    @When("the user clicks on Customer Login")
    public void clickCustomerLogin() {
        homePage.clickCustomerLoginButton();
    }

    @When("the user selects {string} from the customer list")
    public void selectCustomer(String customerName) {
        customerLoginPage.selectCustomer(customerName);
    }

    @When("the user clicks on Login")
    public void clickLogin() {
        customerLoginPage.clickLoginButton();
    }

    @Then("the customer account page should be displayed")
    public void verifyCustomerAccount() {
        Assert.assertTrue(customerAccountPage.isCustomerAccountDisplayed());
    }

    @Then("the customer name should be {string}")
    public void verifyCustomerName(String customerName) {
        Assert.assertEquals(customerName, customerAccountPage.getCustomerName());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}