package tests;

import org.testng.annotations.Test;

import utils.BaseClass;
import pages.BalanceEnquiryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class BalanceEnquiryTest extends BaseClass {

    @Test
    public void verifyBalanceEnquiry() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        BalanceEnquiryPage balance =
                new BalanceEnquiryPage(driver);

        balance.checkBalance();
    }
}