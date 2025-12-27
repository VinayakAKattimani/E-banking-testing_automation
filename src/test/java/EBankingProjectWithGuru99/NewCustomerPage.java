package EBankingProjectWithGuru99;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NewCustomerPage {
    WebDriver driver;
    WebDriverWait wait;


    public NewCustomerPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public boolean isNewCustomerPageDisplayed(){
        return driver.findElement(By.xpath("//p[contains(text(),'Add New Customer')]")).isDisplayed();
    }

    public void enterName(String name){
        WebElement nameSpace = driver.findElement(By.xpath("//input[@name = 'name']"));
        nameSpace.clear();
        nameSpace.sendKeys(name);
    }
    public boolean isNameValid(){
        return driver.findElement(By.xpath("//label[@id = 'message']")).isDisplayed();
    }

    public void selectGender(String gender) {
        List<WebElement> radios = driver.findElements(By.name("rad1"));

        if (gender.trim().equalsIgnoreCase("male")) {
            radios.get(0).click();
        }
        else if (gender.trim().equalsIgnoreCase("female")) {
            radios.get(1).click();
        }
    }


    public boolean isGenderSelected(String gender) {
        List<WebElement> radios = driver.findElements(By.name("rad1"));

        if (gender.equalsIgnoreCase("male")) {
            return radios.get(0).isSelected();
        } else if (gender.equalsIgnoreCase("female")) {
            return radios.get(1).isSelected();
        }
        return false;
    }




    public void selectDOB(String date) {
       driver.findElement(By.xpath("//input[@type='date']")).sendKeys(date);

    }



    public void enterAddress(String Add){
        driver.findElement(By.xpath("//textarea[@name = 'addr']")).sendKeys(Add);
    }



    public void allAddressDetails( String city, String state, String pinNum, String phoneNum, String emailId){
        List<WebElement> alldetails = driver.findElements(By.xpath("//input[@type = 'text']"));

        for(WebElement detail : alldetails){
//            if(detail.getAttribute("name").equals("name")){
//                detail.sendKeys(name);
//            } else
            if (detail.getAttribute("name").equals("city")) {
                detail.sendKeys(city);
            }else if (detail.getAttribute("name").equals("state")) {
                detail.sendKeys(state);
            }else if (detail.getAttribute("name").equals("pinno")) {
                detail.sendKeys(pinNum);
            }else if (detail.getAttribute("name").equals("telephoneno")) {
                detail.sendKeys(phoneNum);
            }else if (detail.getAttribute("name").equals("emailid")) {
                detail.sendKeys(emailId);
            }
        }
    }
    public String isResetWorks(){
//        enterName("vinayak");
//        selectGender("male");
//        selectDOB("27-07-2008");
//        enterAddress("Navi Galli Ainaker");
//        allAddressDetails( "Ainakerr", "Karnataka", "591003", "7255933245","vineeayak@gmail.com");
        driver.findElement(By.xpath("//input[@type='reset']")).click();
        return driver.findElement(By.xpath("//input[@name='name']")).getAttribute("value");
    }

    public void isLoginWorks(){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");
        
        enterName("vinayak");
        selectGender("female");
        selectDOB("27-07-2008");
        enterAddress("Navi Galli Ainaker");
        allAddressDetails( "Ainakerr", "Karnataka", "591003", "7255933245","vineeayak@gmail.com");
        driver.findElement(By.xpath("//input[@type='submit']")).click();

    }




}
