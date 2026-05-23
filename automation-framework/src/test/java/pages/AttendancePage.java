package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AttendancePage {

    WebDriver driver;

    public AttendancePage(WebDriver driver) {

        this.driver = driver;
    }

    By qrInput = By.id("qrInput");

    By submitButton = By.tagName("button");

    By message = By.id("message");

    public void enterQRCode(String code) {

        driver.findElement(qrInput).sendKeys(code);
    }

    public void clickSubmit() {

        driver.findElement(submitButton).click();
    }

    public String getMessage() {

        return driver.findElement(message).getText();
    }
}