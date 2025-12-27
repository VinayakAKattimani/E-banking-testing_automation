package EBankingProjectWithGuru99;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteAccountPage {
    WebDriver driver;

    public DeleteAccountPage(WebDriver driver){
        this.driver = driver;
    }

    By AccountNumSpace = By.xpath("//input[@name = 'accountno']");
    By SubmitButton = By.xpath("//input[@name = 'AccSubmit']");
    By ResetButton = By.xpath("//input[@name = 'res']");


    public void EnterAccountNum(String AccNum) {
        driver.findElement(AccountNumSpace).clear();
        driver.findElement(AccountNumSpace).sendKeys(AccNum);
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(By.xpath("//label[@id = 'message2']")).isDisplayed();
    }

    public boolean resetButtonWork() {
        driver.findElement(ResetButton).click();
        String after = driver.findElement(AccountNumSpace).getAttribute("value");

        return after.equals("");
    }

    public String loginButtonWorks(String AccNum) throws InterruptedException {
        if (AccNum == "") {
//            EnterAccountNum(AccNum);
            driver.findElement(SubmitButton).click();
            Thread.sleep(1000);
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } else {
            EnterAccountNum(AccNum);
            driver.findElement(SubmitButton).click();
            return driver.findElement(By.xpath("/html/body")).getAttribute("value");
        }
    }
}
