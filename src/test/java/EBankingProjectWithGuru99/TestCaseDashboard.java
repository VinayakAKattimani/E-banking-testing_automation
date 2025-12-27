package EBankingProjectWithGuru99;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCaseDashboard extends BaseTest {

    LoginPage loginPage;
    DashBoardPage dashboard;

    @BeforeClass
    public void loginOnce(){
        loginPage = new LoginPage(driver); // your existing LoginPage
        dashboard = new DashBoardPage(driver);

        // Login
        loginPage.enterCredentials("mngr648909", "edYryqU");

        // Verify dashboard
//        Assert.assertTrue(loginPage.isDashboadDisplayed(), "Dashboard not displayed after login");
    }
//    @BeforeTest
//    public void timeot() throws InterruptedException {
//        Thread.sleep(1000);
//    }

    @DataProvider(name = "dashboardMenus", parallel = false)
    public Object[][] getMenus() {
        return new Object[][]{
                {"New Customer"},
                {"Edit Customer"},
                {"Delete Customer"},
                {"New Account"},
                {"Delete Account"},
                {"Mini Statement"},
                {"Customised Statement"}
        };
    }

    @Test(dataProvider = "dashboardMenus")
    public void verifyDashboardMenuNavigation(String menuName) {
        SoftAssert softAssert = new SoftAssert();

        dashboard = new DashBoardPage(driver); // re-init every test if needed

        try {
            dashboard.clickMenu(menuName);
            boolean headingDisplayed = dashboard.isHeadingDisplayed();

            // If Delete Customer fails, mark as bug but continue
            if (menuName.equalsIgnoreCase("Delete Customer") && !headingDisplayed) {
                softAssert.fail("BUG: Delete Customer link failed. Page heading not displayed.");
            } else {
                softAssert.assertTrue(
                        headingDisplayed,
                        "Page heading not displayed for menu: " + menuName
                );
            }

        } catch (Exception e) {
            if (menuName.equalsIgnoreCase("Delete Customer")) {
                softAssert.fail("BUG: Delete Customer link threw exception: " + e.getMessage());
            } else {
                throw e; // For other links, let the test fail normally
            }
        } finally {
            dashboard.backToDashboard();
            softAssert.assertAll();
        }
    }




}
