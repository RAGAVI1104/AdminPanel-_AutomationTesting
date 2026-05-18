package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPage;

public class DynamicTest extends BaseTest {

    @Test
    public void verifyHiddenFieldPresentTest() {

        try {

            DynamicPage dynamicPage =
                    new DynamicPage(driver);

            dynamicPage.openHiddenFieldsPage();

            Assert.assertTrue(
                    dynamicPage.isPageBodyDisplayed(),
                    "Hidden field page not loaded"
            );

        } catch (Exception e) {

            Assert.fail(
                    "Hidden field test failed: "
                            + e.getMessage()
            );
        }
    }

    @Test
    public void verifyRedirectPageTest() {

        try {

            DynamicPage dynamicPage =
                    new DynamicPage(driver);

            dynamicPage.openRedirectPage();

            Assert.assertTrue(
                    dynamicPage.isPageBodyDisplayed(),
                    "Redirect page not loaded"
            );

        } catch (Exception e) {

            Assert.fail(
                    "Redirect page test failed: "
                            + e.getMessage()
            );
        }
    }
    @Test
    public void verifyDynamicButtonPageLoadedTest() {

        try {

            DynamicPage dynamicPage =
                    new DynamicPage(driver);

            dynamicPage.openDynamicButtonsPage();

            Assert.assertTrue(
                    dynamicPage.isPageBodyDisplayed(),
                    "Dynamic button page not loaded"
            );

        } catch (Exception e) {

            Assert.fail(
                    "Dynamic button page test failed: "
                            + e.getMessage()
            );
        }
    }
}