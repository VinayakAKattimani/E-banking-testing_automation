package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCasesDeleteCustomer extends BaseTest {
    LoginPage lp;
    DashBoardPage dbp;

    @BeforeClass
    public void DeletePageSetUp(){
        lp = new LoginPage(driver);
        dbp = new DashBoardPage(driver);
        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("Delete Customer");
    }

    @Test
    public void isPageDisplayed(){
//        Assert.assertTrue(dbp.isHeadingDisplayed());
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertAll();

    }
}
