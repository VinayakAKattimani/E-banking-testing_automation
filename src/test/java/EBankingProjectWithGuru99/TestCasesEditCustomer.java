package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCasesEditCustomer extends BaseTest{
    LoginPage lp;
    EditCustomerPage ep;
    DashBoardPage dbp;

    @BeforeClass
    public void setUpOnce(){
        lp = new LoginPage(driver);
        ep = new EditCustomerPage(driver);
        dbp = new DashBoardPage(driver);

        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("Edit Customer");
    }

    @Test(priority = 1)
    public void isEditCustDisplay(){
        Assert.assertTrue(ep.isEditCustomerDisplayed());
    }
    @Test(priority = 2)
    public void CusIdSpaceCheckWithNull(){
        Assert.assertTrue(!ep.enterCustomerId("123456789"));


    }

    @Test(priority = 3)
    public void CusIdSpaceCheckWithInvalid(){
        Assert.assertTrue(ep.enterCustomerId("ghfsdte"));
    }
    @Test(priority = 4)
    public void resetButtonWorks(){
        Assert.assertTrue(ep.resetButton());
    }

    @Test(priority = 5)
    public void loginWithEmptyField(){
        String rt = ep.loginButton("");
        Assert.assertEquals(rt,"Please fill all fields");

    }
    @Test(priority = 6)
    public void loginWithNonEmptyField(){
        String rt = ep.loginButton("123456789");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(rt,"Edit Customer Page");
        softAssert.assertAll();
    }


}
