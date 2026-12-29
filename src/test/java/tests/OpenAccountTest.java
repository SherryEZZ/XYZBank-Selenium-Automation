package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.BankManagerPage;
import pages.OpenAccountPage;

public class OpenAccountTest extends BaseTest {
    @Test
    public void verifyOpenNewAccount() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        OpenAccountPage openAccountPage = new OpenAccountPage(driver);

        homePage.clickBankManagerLoginButton();

        bankManagerPage.clickOpenAccountButton();

        openAccountPage.selectCustomer("Harry Potter");
        openAccountPage.selectCurrency("Dollar");
        openAccountPage.clickProcessButton();

        String actualMessage = openAccountPage.getAlertMessageAndAccept();

        Assert.assertTrue(actualMessage.contains("Account created successfully"),
                "Account creation failed! Actual message: " + actualMessage
        );
    }
}