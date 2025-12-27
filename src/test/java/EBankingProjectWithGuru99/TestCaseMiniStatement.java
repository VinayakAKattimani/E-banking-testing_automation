package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCaseMiniStatement extends BaseTest{
    LoginPage lp;
    DashBoardPage dbp;
    MiniStatementPage msp;

    @BeforeClass
    public void EditAccountPageSetup(){
        lp = new LoginPage(driver);
        dbp = new DashBoardPage(driver);
        msp = new MiniStatementPage(driver);


        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("Mini Statement");
    }

    @Test(priority = 1)
    public void editCustomerPageDisplay(){
        Assert.assertTrue(dbp.isHeadingDisplayed());
    }

    @Test(priority = 2)
    public void enterValidAccNum(){
        msp.EnterAccountNum("123456789");
        Assert.assertFalse(msp.isErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void enterInvalidAccNum(){
        msp.EnterAccountNum("1shbjhdb");
        Assert.assertTrue(msp.isErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void IsResetButtonWorks(){
        Assert.assertTrue(msp.resetButtonWork());
    }
    @Test(priority = 5)
    public void isSubmitButtonWorksWithEmptyField() throws InterruptedException {
        String orange = msp.loginButtonWorks("");
        Assert.assertEquals(orange,"Please fill all fields");
    }
    @Test(priority = 6)
    public void isSubmitButtonWorksWithNonEmptyField() throws InterruptedException {
        String best = msp.loginButtonWorks("123456789");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(best, "EditAccountPage");
        softAssert.assertAll();
    }
}
