package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By username = By.id("username");
    By password = By.id("password");
    By loginButton = By.cssSelector("button[type='submit']");
    By message = By.id("flash");
    By logoutButton = By.cssSelector("a[href='/logout']");

    // Page actions
    public void login(String user, String pass) {

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String getMessage() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(message)
        ).getText();
    }

    public void logout() {

        wait.until(
            ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();
    }
}