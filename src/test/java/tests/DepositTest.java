package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CustomerLoginPage;
import pages.CustomerAccountPage;

public class DepositTest extends BaseTest {
    @Test
    public void verifyValidDeposit() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();
        int depositAmount = 500;

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount(String.valueOf(depositAmount));
        customerAccountPage.clickDepositButton();

        Assert.assertEquals(customerAccountPage.getDepositMessage(), "Deposit Successful", "Deposit message is incorrect!");

        int actualBalance = customerAccountPage.getBalance();
        int expectedBalance = initialBalance + depositAmount;

        Assert.assertEquals(actualBalance, expectedBalance, "Balance is incorrect after deposit!");
    }
    @Test
    public void verifyNegativeDeposit() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount("-500");
        customerAccountPage.clickDepositButton();

        int actualBalance = customerAccountPage.getBalance();

        Assert.assertEquals(actualBalance, initialBalance,
                "Negative deposit should not change the balance!");
    }
    @Test
    public void verifyBalanceAfterMultipleDeposits() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount("500");
        customerAccountPage.clickDepositButton();

        wait.until(d -> customerAccountPage.getBalance() == initialBalance + 500);

        Assert.assertEquals(customerAccountPage.getBalance(), initialBalance + 500);

        customerAccountPage.enterDepositAmount("300");
        customerAccountPage.clickDepositButton();

        wait.until(d -> customerAccountPage.getBalance() == initialBalance + 800);

        Assert.assertEquals(customerAccountPage.getBalance(), initialBalance + 800,
                "Balance is incorrect after multiple deposits!"
        );
    }
}