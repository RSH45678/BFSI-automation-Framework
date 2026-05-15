package tests;

import org.testng.annotations.Test;

import utils.BaseClass;
import pages.LoginPage;
import pages.LogoutPage;
import utils.ConfigReader;

public class LogoutTest extends BaseClass {

    @Test
    public void verifyLogout() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        LogoutPage logout =
                new LogoutPage(driver);

        logout.logout();
    }
}