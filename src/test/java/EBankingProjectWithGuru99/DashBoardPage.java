package EBankingProjectWithGuru99;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashBoardPage {

    WebDriver driver;
    By heading = By.xpath("//p[@class='heading3']");
    By managerLink = By.xpath("//a[contains(text(),'Manager')]"); // back to dashboard

    public DashBoardPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickMenu(String menuName) {

        // Wait for link to be visible and clickable
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(text(),'" + menuName + "')]")
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll element into view
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        // Small offset to avoid overlapping header
        js.executeScript("window.scrollBy(0, -120);");

        // Click using JS
        js.executeScript("arguments[0].click();", element);

        // Optional: small sleep to let page load fully
        try { Thread.sleep(500); } catch (InterruptedException e) { }
    }

    // Verify heading of page
    public boolean isHeadingDisplayed(){
        return driver.findElement(heading).isDisplayed();
    }

    // Navigate back to dashboard after checking a page
    public void backToDashboard(){
        driver.findElement(managerLink).click();
    }
}
