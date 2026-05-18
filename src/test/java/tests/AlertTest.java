package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void verifyAlertPageLoadedTest() {
        try {
            AlertPage alertPage = new AlertPage(driver);

            alertPage.openAlertPage();

            Assert.assertTrue(alertPage.isAlertPageDisplayed(),
                    "Alert page is not displayed");

        } catch (Exception e) {
            Assert.fail("Alert page load test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifySimpleAlertAcceptTest() {
        try {
            AlertPage alertPage = new AlertPage(driver);

            alertPage.openAlertPage();
            alertPage.acceptSimpleAlert();

            Assert.assertTrue(alertPage.isAlertPageDisplayed(),
                    "Simple alert was not handled properly");

        } catch (Exception e) {
            Assert.fail("Simple alert accept test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyConfirmAcceptTest() {
        try {
            AlertPage alertPage = new AlertPage(driver);

            alertPage.openAlertPage();
            alertPage.acceptConfirmAlert();

            Assert.assertTrue(alertPage.getConfirmResult().contains("true"),
                    "Confirm accept result is not true");

        } catch (Exception e) {
            Assert.fail("Confirm accept test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyConfirmDismissTest() {
        try {
            AlertPage alertPage = new AlertPage(driver);

            alertPage.openAlertPage();
            alertPage.dismissConfirmAlert();

            Assert.assertTrue(alertPage.getConfirmResult().contains("false"),
                    "Confirm dismiss result is not false");

        } catch (Exception e) {
            Assert.fail("Confirm dismiss test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyPromptAlertTest() {
        try {
            AlertPage alertPage = new AlertPage(driver);

            alertPage.openAlertPage();
            alertPage.enterPromptText("Ragavi");

            Assert.assertTrue(alertPage.getPromptResult().contains("Ragavi"),
                    "Prompt entered text is not displayed");

        } catch (Exception e) {
            Assert.fail("Prompt alert test failed: " + e.getMessage());
        }
    }
}