package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class FormPage extends BasePage {

    private By username = By.name("username");
    private By password = By.name("password");
    private By comments = By.name("comments");
    private By checkbox1 = By.cssSelector("input[value='cb1']");
    private By radioButton = By.cssSelector("input[value='rd2']");
    private By dropdown = By.name("dropdown");
    private By submitButton = By.cssSelector("input[type='submit']");
    private By submittedValuesHeader = By.tagName("h1");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void openFormPage() {
        driver.get("https://testpages.eviltester.com/styled/basic-html-form-test.html");
    }

    public void enterUsername(String user) {
        enterText(username, user);
    }

    public void enterPassword(String pass) {
        enterText(password, pass);
    }

    public void enterComments(String comment) {
        enterText(comments, comment);
    }

    public void selectCheckbox() {
        clickElement(checkbox1);
    }

    public void selectRadioButton() {
        clickElement(radioButton);
    }

    public void selectDropdown(String option) {
        Select select = new Select(waitForElement(dropdown));
        select.selectByVisibleText(option);
    }

    public void submitForm() {
        clickElement(submitButton);
    }

    public void fillBasicForm(String user, String pass, String comment, String option) {
        enterUsername(user);
        enterPassword(pass);
        enterComments(comment);
        selectCheckbox();
        selectRadioButton();
        selectDropdown(option);
    }

    public boolean isConfirmationDisplayed() {

        return driver.getCurrentUrl().contains("html-form")
                && driver.getPageSource().contains("submit");
    }

    public boolean isSubmittedValuePresent(String value) {
        return driver.getPageSource().contains(value);
    }
}