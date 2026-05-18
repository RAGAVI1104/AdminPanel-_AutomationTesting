package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends BaseTest {

    @Test
    public void verifyIframeTextTest() {
        try {
            FramePage framePage = new FramePage(driver);

            framePage.openIframePage();
            framePage.switchToFirstFrame();

            String frameText = framePage.getFrameText();

            Assert.assertTrue(frameText.length() > 0,
                    "Iframe text is not accessible");

        } catch (Exception e) {
            Assert.fail("Iframe text test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifySwitchBackToMainPageTest() {
        try {
            FramePage framePage = new FramePage(driver);

            framePage.openIframePage();
            framePage.switchToFirstFrame();
            framePage.switchBackToMainPage();

            Assert.assertTrue(framePage.isMainPageAccessible(),
                    "Main page is not accessible after switching back");

        } catch (Exception e) {
            Assert.fail("Switch back to main page test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyFramesExamplePageTest() {
        try {
            FramePage framePage = new FramePage(driver);

            framePage.openFramesExamplePage();

            Assert.assertTrue(driver.getCurrentUrl().contains("frames"),
                    "Frames page URL is not correct");

        } catch (Exception e) {
            Assert.fail("Frames example page test failed: " + e.getMessage());
        }
    }
}