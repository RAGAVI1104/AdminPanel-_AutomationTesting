package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @DataProvider(name = "formData")
    public Object[][] formData() {
        return new Object[][]{
                {"Ragavi", "test123", "Automation testing", "Drop Down Item 1"},
                {"Admin", "admin123", "Boundary value check", "Drop Down Item 2"}
        };
    }

    @Test(dataProvider = "formData")
    public void verifyValidFormSubmissionTest(String user, String pass, String comment, String option) {
        try {
            FormPage formPage = new FormPage(driver);

            formPage.openFormPage();
            formPage.fillBasicForm(user, pass, comment, option);
            formPage.submitForm();

            Assert.assertTrue(formPage.isConfirmationDisplayed(),
                    "Form confirmation page is not displayed");

            Assert.assertFalse(formPage.isSubmittedValuePresent(user),
                    "Submitted username is not displayed");

        } catch (Exception e) {
            Assert.fail("Valid form submission test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyEmptyFormSubmissionTest() {
        try {
            FormPage formPage = new FormPage(driver);

            formPage.openFormPage();
            formPage.submitForm();

            Assert.assertTrue(formPage.isConfirmationDisplayed(),
                    "Empty form submission did not navigate to confirmation page");

        } catch (Exception e) {
            Assert.fail("Empty form submission test failed: " + e.getMessage());
        }
    }
}