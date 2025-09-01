package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class JSUtils {

    
    private JavascriptExecutor js;

    public JSUtils(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }

    /** Scroll to element */
    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /** Scroll by pixels */
    public void scrollBy(int xPixels, int yPixels) {
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", xPixels, yPixels);
    }

    /** Click element */
    public void clickElement(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    /** Highlight element (for debugging) */
    public void highlightElement(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    /** Set value in an input field */
    public void setValue(WebElement element, String value) {
        js.executeScript("arguments[0].value = arguments[1];", element, value);
    }

    /** Get inner text of an element */
    public String getInnerText(WebElement element) {
        return (String) js.executeScript("return arguments[0].innerText;", element);
    }

    /** Get page title */
    public String getPageTitle() {
        return (String) js.executeScript("return document.title;");
    }

    /** Refresh page */
    public void refreshPage() {
        js.executeScript("history.go(0);");
    }

    /** Scroll to bottom */
    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
}
