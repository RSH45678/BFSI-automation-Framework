package tests;

import org.testng.annotations.Test;

import utils.BaseClass;
import pages.DepositPage;
import pages.LoginPage;
import utils.ConfigReader;

public class DepositTest extends BaseClass {

    @Test
    public void verifyDeposit() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        DepositPage deposit =
                new DepositPage(driver);

        deposit.depositAmount();
    }
}