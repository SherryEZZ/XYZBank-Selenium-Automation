package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CustomerLoginPage;
import pages.CustomerAccountPage;

public class CustomerLogoutTest extends BaseTest {
    @Test
    public void verifyCustomerLogout() {

        HomePage homePage = new HomePage(driver);
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        CustomerAccountPage customerAccountPage = new CustomerAccountPage(driver);

        homePage.clickCustomerLoginButton();
        customerLoginPage.selectCustomer("Harry Potter");
        customerLoginPage.clickLoginButton();

        Assert.assertTrue(customerAccountPage.isCustomerAccountDisplayed(),
                "Customer account page is not displayed!"
        );

        customerAccountPage.clickLogoutButton();

        Assert.assertTrue(customerLoginPage.isCustomerLoginPageDisplayed(),
                "Logout failed!"
        );
    }
}