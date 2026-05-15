package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditAccountPage {

    WebDriver driver;

    public EditAccountPage(WebDriver driver) {

        this.driver = driver;
    }

    By editAccountLink =
    		By.xpath("//a[text()='Edit Account']");

    By accountNo =
            By.name("accountno");

    By submitBtn =
            By.name("AccSubmit");

    public void editAccount() {

        driver.findElement(editAccountLink)
                .click();

        driver.findElement(accountNo)
                .sendKeys("69465");

        driver.findElement(submitBtn)
                .click();
    }
}