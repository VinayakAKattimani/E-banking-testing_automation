package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCaseDeleteAccount extends BaseTest{
        LoginPage lp;
        DashBoardPage dbp;
        DeleteAccountPage dap;

        @BeforeClass
        public void EditAccountPageSetup(){
            lp = new LoginPage(driver);
            dbp = new DashBoardPage(driver);
            dap = new DeleteAccountPage(driver);


            lp.enterCredentials("mngr648909", "edYryqU");
            dbp.clickMenu("Delete Account");
        }

        @Test(priority = 1)
        public void editCustomerPageDisplay(){
            Assert.assertTrue(dbp.isHeadingDisplayed());
        }

        @Test(priority = 2)
        public void enterValidAccNum(){
            dap.EnterAccountNum("123456789");
            Assert.assertFalse(dap.isErrorMessageDisplayed());
        }

        @Test(priority = 3)
        public void enterInvalidAccNum(){
            dap.EnterAccountNum("1shbjhdb");
            Assert.assertTrue(dap.isErrorMessageDisplayed());
        }

        @Test(priority = 4)
        public void IsResetButtonWorks(){
            Assert.assertTrue(dap.resetButtonWork());
        }
        @Test(priority = 5)
        public void isSubmitButtonWorksWithEmptyField() throws InterruptedException {
            String orange = dap.loginButtonWorks("");
            Assert.assertEquals(orange,"Please fill all fields");
        }
        @Test(priority = 6)
        public void isSubmitButtonWorksWithNonEmptyField() throws InterruptedException {
            String best = dap.loginButtonWorks("123456789");
            SoftAssert softAssert = new SoftAssert();
            softAssert.assertEquals(best, "EditAccountPage");
            softAssert.assertAll();
        }
    }

