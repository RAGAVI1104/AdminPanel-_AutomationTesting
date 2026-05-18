package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    private By alertButton = By.id("alertexamples");
    private By confirmButton = By.id("confirmexample");
    private By promptButton = By.id("promptexample");

    private By confirmResult = By.id("confirmreturn");
    private By promptResult = By.id("promptreturn");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertPage() {
        driver.get("https://testpages.eviltester.com/styled/alerts/alert-test.html");
    }

    public void acceptSimpleAlert() {
        clickElement(alertButton);
        Alert alert = switchToAlert();
        alert.accept();
    }

    public void acceptConfirmAlert() {
        clickElement(confirmButton);
        Alert alert = switchToAlert();
        alert.accept();
    }

    public void dismissConfirmAlert() {
        clickElement(confirmButton);
        Alert alert = switchToAlert();
        alert.dismiss();
    }

    public void enterPromptText(String text) {
        clickElement(promptButton);
        Alert alert = switchToAlert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getConfirmResult() {
        return getText(confirmResult);
    }

    public String getPromptResult() {
        return getText(promptResult);
    }

    public boolean isAlertPageDisplayed() {
        return driver.getCurrentUrl().contains("alert");
    }
}