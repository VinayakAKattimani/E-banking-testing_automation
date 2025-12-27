package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestCaseLogin extends BaseTest {

    LoginPage lp;

    @BeforeClass
    public void setLogin() {
        lp = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void isLoginPageDisplayed() {
        Assert.assertTrue(lp.isBankingLoginPageDisplayed());
    }

    @Test(priority = 2)
    public void doLoginWithEmptyField() {
        lp.enterCredentials("", "");
        Assert.assertEquals(lp.getAlertTextAndAccept(), "User is not valid");
    }

    @Test(priority = 3)
    public void doLoginWithInvalidCreds() {
        lp.enterCredentials("udwhfbc", "xudih");
        Assert.assertEquals(lp.getAlertTextAndAccept(), "User is not valid");
    }

    @Test(priority = 4)
    public void verifyResetButton() {
        lp.typeCredentials("abc", "xyz");
        Assert.assertEquals(lp.clickResetAndGetUsername(), "");
    }

    @Test(priority = 5)
    public void doLoginWithValidCreds() {
        lp.enterCredentials("mngr648909", "edYryqU");
        Assert.assertTrue(lp.isDashboadDisplayed());
    }
}
