package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BalanceEnquiryPage {

    WebDriver driver;

    public BalanceEnquiryPage(WebDriver driver) {

        this.driver = driver;
    }

    By balanceLink =
            By.linkText("Balance Enquiry");

    By accountNo =
            By.name("accountno");

    By submitBtn =
            By.name("AccSubmit");

    public void checkBalance() {

        driver.findElement(balanceLink)
                .click();

        driver.findElement(accountNo)
                .sendKeys("69465");

        driver.findElement(submitBtn)
                .click();
    }
}
