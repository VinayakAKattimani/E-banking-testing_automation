package EBankingProjectWithGuru99;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomisedStatementPage {
    WebDriver driver;
    public CustomisedStatementPage(WebDriver driver){
        this.driver=driver;
    }
    By AccountNumSpace = By.xpath("//input[@name = 'accountno']");
    By FromDate = By.xpath("//input[@name = 'fdate']");
    By ToDate = By.xpath("//input[@name = 'tdate']");
    By LowAmt = By.xpath("//input[@name = 'loweramt']");
    By NumOfTrans = By.xpath("//input[@name = 'tranno']");
    By SubmitButton = By.xpath("//input[@name = 'AccSubmit']");
    By ResetButton = By.xpath("//input[@name = 'res']");


    public void EnterAccountNum(String AccNum) {
        driver.findElement(AccountNumSpace).clear();
        driver.findElement(AccountNumSpace).sendKeys(AccNum);
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(By.xpath("//label[@id = 'message2']")).isDisplayed();
    }
    public void enterAllDate(String Fdate, String Tdate){
        driver.findElement(FromDate).clear();
        driver.findElement(ToDate).clear();
        driver.findElement(FromDate).sendKeys(Fdate);
        driver.findElement(ToDate).sendKeys(Tdate);
    }
    public String isDateSimilarErrorDisplayed(String Fdate, String Tdate){
        String str = "";
        if(!Fdate.equals(Tdate)){
          str = "ok";
        }
        return str;
    }

    public String enterAmtLmt(String amount){
        driver.findElement(LowAmt).clear();
        driver.findElement(LowAmt).sendKeys(amount);

        return "valid";
    }
    public String enterNumTrans(String amount){
        driver.findElement(NumOfTrans).clear();
        driver.findElement(NumOfTrans).sendKeys(amount);

        return "valid";
    }



    public boolean resetButtonWork() {
        driver.findElement(ResetButton).click();
        String after = driver.findElement(AccountNumSpace).getAttribute("value");

        return after.equals("");
    }

    public String loginButtonWorks(String AccNum, String Fdate, String Tdate, String Amount, String NoTrans) throws InterruptedException {
        if (AccNum == "" ) {
//            EnterAccountNum(AccNum);
            driver.findElement(SubmitButton).click();
//            Thread.sleep(1000);
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } else {
            EnterAccountNum(AccNum);
            enterAllDate(Fdate,Tdate);
            enterAmtLmt(Amount);
            enterNumTrans(NoTrans);
            driver.findElement(SubmitButton).click();
            return driver.getTitle();
        }
    }
}
