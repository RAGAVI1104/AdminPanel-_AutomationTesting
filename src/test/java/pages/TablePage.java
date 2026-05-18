package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TablePage extends BasePage {

    private By tableHeaders = By.cssSelector("table th");
    private By firstRow = By.cssSelector("table tr:nth-child(2)");
    private By allRows = By.cssSelector("table tr");

    public TablePage(WebDriver driver) {
        super(driver);
    }

    public void openTablePage() {
        driver.get("https://testpages.eviltester.com/styled/tag/table.html");
    }

    public boolean areColumnHeadersPresent() {
        return driver.findElements(tableHeaders).size() > 0;
    }

    public boolean areRowsDisplayed() {
        return driver.findElements(allRows).size() > 1;
    }

    public String getFirstRowText() {
        return getText(firstRow);
    }

    public int getRowCount() {
        return driver.findElements(allRows).size();
    }
}