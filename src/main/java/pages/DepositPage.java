package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DepositPage {

    WebDriver driver;

    public DepositPage(WebDriver driver) {

        this.driver = driver;
    }

    By depositLink =
            By.linkText("Deposit");

    By accountNo =
            By.name("accountno");

    By amount =
            By.name("ammount");

    By description =
            By.name("desc");

    By submitBtn =
            By.name("AccSubmit");

    public void depositAmount() {

        driver.findElement(depositLink)
                .click();

        driver.findElement(accountNo)
                .sendKeys("69465");

        driver.findElement(amount)
                .sendKeys("500");

        driver.findElement(description)
                .sendKeys("Test Deposit");

        driver.findElement(submitBtn)
                .click();
    }
}