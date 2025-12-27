package org.Ebanking;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Calendar;
import java.util.List;

public class TestHandelingCalendars {
    static int targetDay = 0,
            targetMonth = 0,
            targetYear = 0;
    static int currentDay = 0,
            currentMonth = 0,
            currentYear = 0;
    static int jumpMonthsBy = 0;

    static boolean increment = true;

    public static void getCurrentDateMonthAndYear(){
        Calendar cal = Calendar.getInstance();
        currentDay = cal.get(Calendar.DAY_OF_MONTH);
        currentMonth = cal.get(Calendar.MONTH)+1;
        currentYear = cal.get(Calendar.YEAR);
    }
    public static void getTargetDateMonthAndYear(String dateString){
        int firstIndex = dateString.indexOf('/');
        int lastIndex = dateString.lastIndexOf('/');

        String day = dateString.substring(0,firstIndex);
        targetDay = Integer.parseInt(day);

        String month = dateString.substring(firstIndex + 1, lastIndex);
        targetMonth = Integer.parseInt(month);

        String year = dateString.substring(lastIndex+1, dateString.length());
        targetYear = Integer.parseInt(year);
    }

    public static void calculateHowManyMonthsToJump(){
        if((targetMonth - currentMonth)>0){
            jumpMonthsBy = targetMonth - currentMonth ;
        }else {
            jumpMonthsBy = currentMonth - targetMonth;
            increment = false;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        String dateToSet = "16/01/2025";
        getCurrentDateMonthAndYear();
        System.out.println(currentDay+"  "+currentMonth+"  "+currentYear);

        getTargetDateMonthAndYear(dateToSet);
        System.out.println(targetDay+"  "+targetMonth+"  "+targetYear);

        calculateHowManyMonthsToJump();
        System.out.println(jumpMonthsBy);
        System.out.println(increment);


        WebDriver driver = new ChromeDriver();
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.switchTo().frame(0);
        driver.findElement(By.id("datepicker")).click();

        for(int i = 0; i<jumpMonthsBy; i++){
            if(increment){
                driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
            }else {
                driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]/span")).click();
            }
        }

        List<WebElement> rows = driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[1]"));
        List<WebElement> cols = driver.findElements(By.xpath("//table[@class = 'dataTable']/tbody/tr[1]/td"));
        for(int r = 1; r <=rows.size(); r++){
            for (int c = 1; c<=cols.size(); c++){
                if(( Integer.parseInt(driver.findElement(By.xpath("//table[@class = 'dataTable']/tbody/tr["+r+"]/td["+c+"]")).getText()) ==targetDay)){
                    driver.findElement(By.xpath("//table[@class = 'dataTable']/tbody/tr["+r+"]/td["+c+"]")).click();

                }

            }
            System.out.println("\n");
        }

        Thread.sleep(5000);



    }
}

