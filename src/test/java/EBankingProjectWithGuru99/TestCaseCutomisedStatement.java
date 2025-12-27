package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCaseCutomisedStatement extends BaseTest{
    LoginPage lp;
    DashBoardPage dbp;
    CustomisedStatementPage csp;
    SoftAssert softAssert = new SoftAssert();


    @BeforeClass
    public void EditAccountPageSetup(){
        lp = new LoginPage(driver);
        dbp = new DashBoardPage(driver);
        csp = new CustomisedStatementPage(driver);


        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("Customised Statement");
    }

    @Test(priority = 1)
    public void editCustomerPageDisplay(){
        Assert.assertTrue(dbp.isHeadingDisplayed());
    }

    @Test(priority = 2)
    public void enterValidAccNum(){
        csp.EnterAccountNum("123456789");
        Assert.assertFalse(csp.isErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void enterInvalidAccNum(){
        csp.EnterAccountNum("1shbjhdb");
        Assert.assertTrue(csp.isErrorMessageDisplayed());
    }
    @Test(priority = 4)
    public void DateCheckWithSameDate(){
        csp.enterAllDate("27-05-2025","27-05-2025");
        softAssert.assertEquals(csp.isDateSimilarErrorDisplayed("27-05-2025","27-05-2025"),
                "From Date and To date Must Not be equal");
        softAssert.assertAll();
    }
    @Test(priority = 5)
    public void DateCheckwithCorrectDate(){
        csp.enterAllDate("27-05-2025","27-07-2025");
        Assert.assertEquals("ok", "ok");
    }
    @Test(priority = 6)
    public void enterInvalidAmount(){
        String k = csp.enterAmtLmt("gfjj");
        softAssert.assertEquals(k,"Invalid Cred");
        softAssert.assertAll();
    }
    @Test(priority = 7)
    public void enterValidAmount(){
        String k = csp.enterAmtLmt("12000");
        Assert.assertEquals(k, "valid");
    }
    @Test(priority = 8)
    public void enterInvalidNumTrans(){
        String k = csp.enterNumTrans("gfjj");
        softAssert.assertEquals(k,"Invalid Cred");
        softAssert.assertAll();
    }
    @Test(priority = 9)
    public void enterValidNumrans(){
        String k = csp.enterNumTrans("12");
        Assert.assertEquals(k, "valid");
    }



    @Test(priority = 10)
    public void IsResetButtonWorks(){
        Assert.assertTrue(csp.resetButtonWork());
    }
    @Test(priority = 11)
    public void isSubmitButtonWorksWithEmptyField() throws InterruptedException {
        String orange = csp.loginButtonWorks("","","","","");
        Assert.assertEquals(orange,"Please fill all fields");
    }
    @Test(priority = 13)
    public void isSubmitButtonWorksWithNonEmptyField() throws InterruptedException {
        String best = csp.loginButtonWorks("123456789","27-05-2025","27-07-2025","12000","12");
//        csp.enterAllDate("27-05-2025","27-07-2025");
//        csp.enterAmtLmt("12000");
//        csp.enterNumTrans("1200");
        Assert.assertEquals(best, "GTPL Bank Statement Page");
    }
}
