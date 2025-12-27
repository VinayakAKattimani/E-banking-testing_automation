package EBankingProjectWithGuru99;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    By userName = By.name("uid");
    By password = By.name("password");
    By loginBtn = By.name("btnLogin");
    By resetBtn = By.xpath("//input[@type='reset']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isBankingLoginPageDisplayed() {
        return driver.findElement(By.className("barone")).isDisplayed();
    }

    // ONLY type values (no click)
    public void typeCredentials(String u, String p) {
        driver.findElement(userName).clear();
        driver.findElement(password).clear();
        driver.findElement(userName).sendKeys(u);
        driver.findElement(password).sendKeys(p);
    }

    // Type + click login
    public void enterCredentials(String u, String p) {
        typeCredentials(u, p);
        driver.findElement(loginBtn).click();
    }

    public String getAlertTextAndAccept() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public boolean isDashboadDisplayed() {
        return driver.findElement(By.xpath("//a[contains(text(),'Manager')]")).isDisplayed();
    }

    public String clickResetAndGetUsername() {
        driver.findElement(resetBtn).click();
        return driver.findElement(userName).getAttribute("value");
    }
}
