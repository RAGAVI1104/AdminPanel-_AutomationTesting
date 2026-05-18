package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TablePage;

public class TableTest extends BaseTest {

    @Test
    public void verifyTableHeadersTest() {
        try {
            TablePage tablePage = new TablePage(driver);

            tablePage.openTablePage();

            Assert.assertTrue(tablePage.areColumnHeadersPresent(),
                    "Table headers are not present");

        } catch (Exception e) {
            Assert.fail("Table header test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyTableRowsDisplayedTest() {
        try {
            TablePage tablePage = new TablePage(driver);

            tablePage.openTablePage();

            Assert.assertTrue(tablePage.areRowsDisplayed(),
                    "Table rows are not displayed");

        } catch (Exception e) {
            Assert.fail("Table rows test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyFirstRowDataTest() {
        try {
            TablePage tablePage = new TablePage(driver);

            tablePage.openTablePage();

            String firstRowText = tablePage.getFirstRowText();

            Assert.assertTrue(firstRowText.length() > 0,
                    "First row data is empty");

        } catch (Exception e) {
            Assert.fail("First row data test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyTableRowCountTest() {
        try {
            TablePage tablePage = new TablePage(driver);

            tablePage.openTablePage();

            Assert.assertTrue(tablePage.getRowCount() > 1,
                    "Table row count is not valid");

        } catch (Exception e) {
            Assert.fail("Table row count test failed: " + e.getMessage());
        }
    }
}