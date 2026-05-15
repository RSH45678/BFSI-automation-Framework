package tests;

import org.testng.annotations.Test;

import utils.BaseClass;
import pages.EditAccountPage;
import pages.LoginPage;
import utils.ConfigReader;

public class EditAccountTest extends BaseClass {

    @Test
    public void verifyEditAccount() {

        ConfigReader config =
                new ConfigReader();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                config.getUsername(),
                config.getPassword());

        EditAccountPage edit =
                new EditAccountPage(driver);

        edit.editAccount();
    }
}