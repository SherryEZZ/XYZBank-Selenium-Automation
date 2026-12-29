package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.BankManagerPage;
import pages.CustomersPage;
import pages.AddCustomerPage;

public class CustomersTest extends BaseTest {
    @Test
    public void verifySearchExistingCustomer() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        CustomersPage customersPage = new CustomersPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickCustomersButton();

        Assert.assertTrue(
                customersPage.isCustomersPageDisplayed(),
                "Customers page is not displayed!"
        );

        customersPage.searchCustomer("Harry");

        Assert.assertTrue(
                customersPage.isCustomerDisplayed("Harry", "Potter"),
                "Customer was not found!"
        );
    }
    @Test
    public void verifySearchNonExistingCustomer() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        CustomersPage customersPage = new CustomersPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickCustomersButton();

        Assert.assertTrue(
                customersPage.isCustomersPageDisplayed()
        );

        Assert.assertTrue(
                customersPage.isCustomerDisplayed("Harry", "Potter")
        );

        customersPage.searchCustomer("XYZUnknown123");

        Assert.assertTrue(
                customersPage.isCustomersTableEmpty(),
                "Search should return no customers!"
        );
    }
    @Test
    public void verifyDeleteCustomer() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        AddCustomerPage addCustomerPage = new AddCustomerPage(driver);
        CustomersPage customersPage = new CustomersPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickAddCustomerButton();

        addCustomerPage.enterFirstName("TestDelete");
        addCustomerPage.enterLastName("Customer");
        addCustomerPage.enterPostCode("98765");
        addCustomerPage.clickAddCustomerButton();

        Assert.assertTrue(
                addCustomerPage.getAlertMessageAndAccept()
                        .contains("Customer added successfully")
        );

        bankManagerPage.clickCustomersButton();

        customersPage.searchCustomer("TestDelete");

        Assert.assertTrue(
                customersPage.isCustomerDisplayed("TestDelete", "Customer"),
                "Customer was not found before deletion!"
        );

        customersPage.deleteCustomer("TestDelete", "Customer");

        Assert.assertTrue(
                customersPage.isCustomersTableEmpty(),
                "Customer was not deleted successfully!"
        );
    }
}