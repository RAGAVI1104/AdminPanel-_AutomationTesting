package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {

    private By iframe = By.tagName("iframe");
    private By pageBody = By.tagName("body");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public void openIframePage() {
        driver.get("https://testpages.eviltester.com/styled/iframes-test.html");
    }

    public void openFramesExamplePage() {
        driver.get("https://testpages.eviltester.com/styled/frames/frames-test.html");
    }

    public void switchToFirstFrame() {
        waitForElement(iframe);
        driver.switchTo().frame(driver.findElement(iframe));
    }

    public String getFrameText() {
        return getText(pageBody);
    }

    public void switchBackToMainPage() {
        driver.switchTo().defaultContent();
    }

    public boolean isMainPageAccessible() {
        return driver.findElement(pageBody).isDisplayed();
    }
}