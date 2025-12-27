package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCasesNewCust extends BaseTest{
    LoginPage lp;
    DashBoardPage dbp;
    NewCustomerPage ncp;


    @BeforeClass
    public void OnceSetUp(){
        lp = new LoginPage(driver);
        dbp = new DashBoardPage(driver);
        ncp = new NewCustomerPage(driver);

        lp.enterCredentials("mngr648909", "edYryqU");
        dbp.clickMenu("New Customer");
    }

    @Test(priority = 1)
    public void verifyPageDisplayed(){
        Assert.assertTrue(ncp.isNewCustomerPageDisplayed());
    }
    @Test(priority = 2)
    public void enterNewCustomerValidName(){
        SoftAssert softAssert = new SoftAssert();
        ncp.enterName("Vinayak Kattimani");
        softAssert.assertFalse(ncp.isNameValid());
        softAssert.assertAll();

    }

    @Test(priority = 3)
    public void enterNewCustomerInvalidName(){
        ncp.enterName("Vinayak");
        Assert.assertTrue(!ncp.isNameValid());
    }

    @Test(priority = 4)
    public void enterGender(){

        ncp.selectGender("female");
        Assert.assertTrue(ncp.isGenderSelected("female"));
    }
    @Test(priority = 5)
    public void enterDOB(){
        ncp.selectDOB("27-07-2008");
    }
    @Test(priority = 6)
    public void enterAddressFull(){
        ncp.enterAddress("Navi Galli Ainaker");
    }

    @Test(priority = 7)
    public void enterAllDetails(){
        ncp.allAddressDetails( "Ainakerr", "Karnataka", "591003", "7255933245","vineeayak@gmail.com");
    }

    @Test(priority = 8)
    public void resetButtonCheck(){
        Assert.assertEquals(ncp.isResetWorks(),"");
    }

    @Test(priority = 9)
    public void loginButton(){
        ncp.isLoginWorks();
    }
}
