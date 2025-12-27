package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCaseEditAccount extends BaseTest{
    LoginPage lp;
    DashBoardPage dbp;
    EditAccountPage eap;

    @BeforeClass
    public void EditAccountPageSetup(){
        lp = new LoginPage(driver);
        dbp = new DashBoardPage(driver);
        eap = new EditAccountPage(driver);


        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("Edit Account");
    }

    @Test(priority = 1)
    public void editCustomerPageDisplay(){
        Assert.assertTrue(dbp.isHeadingDisplayed());
    }

    @Test(priority = 2)
    public void enterValidAccNum(){
        eap.EnterAccountNum("123456789");
        Assert.assertFalse(eap.isErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void enterInvalidAccNum(){
        eap.EnterAccountNum("1shbjhdb");
        Assert.assertTrue(eap.isErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void IsResetButtonWorks(){
        Assert.assertTrue(eap.resetButtonWork());
    }
    @Test(priority = 5)
    public void isSubmitButtonWorksWithEmptyField() throws InterruptedException {
        String orange = eap.loginButtonWorks("");
        Assert.assertEquals(orange,"Please fill all fields");
    }
    @Test(priority = 6)
    public void isSubmitButtonWorksWithNonEmptyField() throws InterruptedException {
        String best = eap.loginButtonWorks("123456789");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(best, "EditAccountPage");
        softAssert.assertAll();
    }
}
