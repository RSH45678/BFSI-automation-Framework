package tests;

import org.testng.annotations.Test;

import utils.BaseClass;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLogin() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());
    }
}