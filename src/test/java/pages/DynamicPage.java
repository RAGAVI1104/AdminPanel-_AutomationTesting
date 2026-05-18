package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicPage extends BasePage {

    private By redirectLink = By.id("delaygotobasic");
    private By pageBody = By.tagName("body");

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public void openRedirectPage() {

        driver.get(
                "https://testpages.eviltester.com/styled/javascript-redirect-test.html"
        );
    }

    public void openHiddenFieldsPage() {

        driver.get(
                "https://testpages.eviltester.com/styled/hidden-fields.html"
        );
    }

    public void openDynamicButtonsPage() {

        driver.get(
                "https://testpages.eviltester.com/styled/dynamic-buttons-disabled.html"
        );
    }

    public void clickRedirectButton() {

        clickElement(redirectLink);
    }

    public boolean isHiddenFieldPresent() {

        return driver.getPageSource().contains("hidden");
    }

    public boolean isPageBodyDisplayed() {

        return driver.findElement(pageBody).isDisplayed();
    }

    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }
}