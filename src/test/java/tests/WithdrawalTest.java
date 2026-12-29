package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CustomerLoginPage;
import pages.CustomerAccountPage;

public class WithdrawalTest extends BaseTest {
    @Test
    public void verifyValidWithdrawal() {
        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount("1000");
        customerAccountPage.clickDepositButton();

        Assert.assertEquals(customerAccountPage.getDepositMessage(),
                "Deposit Successful"
        );

        int initialBalance = customerAccountPage.getBalance();
        int withdrawalAmount = 300;

        customerAccountPage.clickWithdrawTab();
        customerAccountPage.enterWithdrawAmount(String.valueOf(withdrawalAmount));
        customerAccountPage.clickWithdrawButton();

        Assert.assertEquals(customerAccountPage.getWithdrawMessage("Transaction successful"),
                "Transaction successful",
                "Withdrawal message is incorrect!"
        );

        int actualBalance = customerAccountPage.getBalance();
        int expectedBalance = initialBalance - withdrawalAmount;

        Assert.assertEquals(actualBalance, expectedBalance,
                "Balance is incorrect after withdrawal!"
        );
    }
    @Test
    public void verifyWithdrawalMoreThanBalance() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();
        int withdrawalAmount = initialBalance + 500;

        customerAccountPage.clickWithdrawTab();
        customerAccountPage.enterWithdrawAmount(String.valueOf(withdrawalAmount));
        customerAccountPage.clickWithdrawButton();

        Assert.assertEquals(
                customerAccountPage.getWithdrawMessage("Transaction Failed. You can not withdraw amount more than the balance."),
                "Transaction Failed. You can not withdraw amount more than the balance."
        );

        Assert.assertEquals(
                customerAccountPage.getBalance(),
                initialBalance,
                "Balance should remain unchanged!"
        );
    }
    @Test
    public void verifyNegativeWithdrawal() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();

        customerAccountPage.clickWithdrawTab();
        customerAccountPage.enterWithdrawAmount("-500");
        customerAccountPage.clickWithdrawButton();

        int actualBalance = customerAccountPage.getBalance();

        Assert.assertEquals(actualBalance, initialBalance,
                "Negative withdrawal should not change the balance!"
        );
    }
    @Test
    public void verifyBalanceAfterMultipleWithdrawals() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount("1000");
        customerAccountPage.clickDepositButton();

        Assert.assertEquals(customerAccountPage.getDepositMessage(),
                "Deposit Successful");

        int initialBalance = customerAccountPage.getBalance();

        customerAccountPage.clickWithdrawTab();
        customerAccountPage.enterWithdrawAmount("300");
        customerAccountPage.clickWithdrawButton();

        wait.until(d -> customerAccountPage.getBalance() == initialBalance - 300);

        Assert.assertEquals(customerAccountPage.getBalance(), initialBalance - 300);

        customerAccountPage.enterWithdrawAmount("200");
        customerAccountPage.clickWithdrawButton();

        wait.until(d -> customerAccountPage.getBalance() == initialBalance - 500);

        Assert.assertEquals(customerAccountPage.getBalance(),
                initialBalance - 500,
                "Balance is incorrect after multiple withdrawals!"
        );
    }
}