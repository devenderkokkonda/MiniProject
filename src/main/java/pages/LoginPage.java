package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    By username = By.name("username");
    By password = By.name("password");
    By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginEnabled() {
        return WaitUtils.waitForVisibility(driver, loginBtn).isEnabled();
    }

    public void login(String user, String pass) {

        WaitUtils.waitForVisibility(driver, username).sendKeys(user);
        WaitUtils.waitForVisibility(driver, password).sendKeys(pass);
        WaitUtils.waitForClickable(driver, loginBtn).click();
    }
}