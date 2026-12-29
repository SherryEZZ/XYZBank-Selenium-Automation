package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.BankManagerPage;
import pages.AddCustomerPage;

public class AddCustomerTest extends BaseTest {
    @Test
    public void verifyAddNewCustomer() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        AddCustomerPage addCustomerPage = new AddCustomerPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickAddCustomerButton();

        addCustomerPage.enterFirstName("Sherry");
        addCustomerPage.enterLastName("Ahmed");
        addCustomerPage.enterPostCode("12345");
        addCustomerPage.clickAddCustomerButton();

        String actualMessage = addCustomerPage.getAlertMessageAndAccept();

        Assert.assertTrue(
                actualMessage.contains("Customer added successfully"),
                "Customer was not added successfully!"
        );
    }
    @Test
    public void verifyDuplicateCustomer() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        AddCustomerPage addCustomerPage = new AddCustomerPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickAddCustomerButton();

        addCustomerPage.enterFirstName("Sara");
        addCustomerPage.enterLastName("Mohamed");
        addCustomerPage.enterPostCode("54321");
        addCustomerPage.clickAddCustomerButton();

        String firstMessage = addCustomerPage.getAlertMessageAndAccept();

        Assert.assertTrue(firstMessage.contains("Customer added successfully"),
                "First customer was not added successfully!");

        addCustomerPage.enterFirstName("Sara");
        addCustomerPage.enterLastName("Mohamed");
        addCustomerPage.enterPostCode("54321");
        addCustomerPage.clickAddCustomerButton();

        String duplicateMessage = addCustomerPage.getAlertMessageAndAccept();

        Assert.assertTrue(duplicateMessage.toLowerCase().contains("duplicate"),
                "Duplicate customer was not rejected! Actual message: " + duplicateMessage
        );
    }
    @Test
    public void verifyAddCustomerWithEmptyFields() {

        HomePage homePage = new HomePage(driver);
        BankManagerPage bankManagerPage = new BankManagerPage(driver);
        AddCustomerPage addCustomerPage = new AddCustomerPage(driver);

        homePage.clickBankManagerLoginButton();
        bankManagerPage.clickAddCustomerButton();

        addCustomerPage.clickAddCustomerButton();

        String validationMessage = addCustomerPage.getFirstNameValidationMessage();

        Assert.assertNotNull(validationMessage);

        Assert.assertFalse(
                validationMessage.isEmpty(), "Validation message should be displayed!"
        );
    }

}