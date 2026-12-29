package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CustomerLoginPage;
import pages.CustomerAccountPage;
import pages.TransactionsPage;

public class TransactionsTest extends BaseTest {

    @Test
    public void verifyTransactionsHistory() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);
        TransactionsPage transactionsPage = new TransactionsPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        int initialBalance = customerAccountPage.getBalance();

        customerAccountPage.clickDepositTab();
        customerAccountPage.enterDepositAmount("1000");
        customerAccountPage.clickDepositButton();

        Assert.assertEquals(
                customerAccountPage.getDepositMessage(),
                "Deposit Successful"
        );

        wait.until(d -> customerAccountPage.getBalance() == initialBalance + 1000);

        customerAccountPage.clickWithdrawTab();
        customerAccountPage.enterWithdrawAmount("300");
        customerAccountPage.clickWithdrawButton();

        Assert.assertEquals(
                customerAccountPage.getWithdrawMessage("Transaction successful"),
                "Transaction successful"
        );

        wait.until(d -> customerAccountPage.getBalance() == initialBalance + 700);

        customerAccountPage.clickTransactionsButton();

        Assert.assertTrue(transactionsPage.isTransactionsPageDisplayed());

        wait.until(d -> {
            if (transactionsPage.hasTransactions()) {
                return true;
            }

            transactionsPage.clickBackButton();
            customerAccountPage.clickTransactionsButton();

            return transactionsPage.hasTransactions();
        });

        Assert.assertTrue(
                transactionsPage.isTransactionDisplayed("1000", "Credit"),
                "Deposit transaction is missing!"
        );

        Assert.assertTrue(
                transactionsPage.isTransactionDisplayed("300", "Debit"),
                "Withdrawal transaction is missing!"
        );

        transactionsPage.clickBackButton();

        Assert.assertTrue(
                customerAccountPage.isCustomerAccountDisplayed(),
                "Customer account page is not displayed!"
        );
    }
}