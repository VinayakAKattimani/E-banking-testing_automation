package EBankingProjectWithGuru99;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditCustomerPage {
    WebDriver driver;
    WebDriverWait wait;

    public EditCustomerPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By Custidspace = By.xpath("//input[@name = 'cusid']");

    public boolean isEditCustomerDisplayed(){
//        driver.findElement(By.xpath("//a[contains(text(),'Edit Customer')]")).click();
        return driver.findElement(By.xpath("//p[contains(text(),'Edit Customer')]")).isDisplayed();
    }

    public Boolean enterCustomerId(String cusId){
        driver.findElement(Custidspace).clear();
        driver.findElement(Custidspace).sendKeys(cusId);
        return driver.findElement(By.xpath("//label[@id = 'message14']")).isDisplayed();
    }
    public boolean resetButton(){
        driver.findElement(By.xpath("//input[@name= 'res']")).click();
        String lv = driver.findElement(Custidspace).getAttribute("value");
        return lv.equals("");

    }

    public String loginButton(String cusId){
        enterCustomerId(cusId);

        if(cusId == ""){
            driver.findElement(By.xpath("//input[@name= 'AccSubmit']")).click();
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        }else {
            driver.findElement(By.xpath("//input[@name= 'AccSubmit']")).click();
            return  driver.findElement(By.xpath("/html/body")).getAttribute("value");
        }
    }




}
