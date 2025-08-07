/*
 * package com.pageobjects.utils;
 * 
 * import org.openqa.selenium.JavascriptExecutor; import
 * org.openqa.selenium.WebElement; import
 * org.openqa.selenium.remote.RemoteWebElement;
 * 
 * import com.google.common.collect.ImmutableMap;
 * 
 * import io.appium.java_client.AppiumBy; import
 * io.appium.java_client.android.AndroidDriver;
 * 
 * public class AndroidActions {
 * 
 * AndroidDriver driver;
 * 
 * public AndroidActions(AndroidDriver driver) { this.driver = driver; }
 * 
 * public Double getFormattedAmount(String amount) { Double price =
 * Double.parseDouble(amount.substring(1)); return price;
 * 
 * }
 * 
 * public void longPressAction(WebElement element) { ((JavascriptExecutor)
 * driver).executeScript("mobile: longClickGesture",
 * ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(),
 * "duration", 2000)); }
 * 
 * public void scrollToEndAction() {
 * 
 * // Type 1 // till where to scroll by element/visible text
 * driver.findElement(AppiumBy.
 * androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"
 * ));
 * 
 * // Type 2 // No prior idea // boolean canScrollMore; // do { // canScrollMore
 * = (Boolean) ((JavascriptExecutor)
 * driver).executeScript("mobile: scrollGesture", ImmutableMap.of( // "left",
 * 100, // "top", 100, // "width", 200, // "height", 200, // "direction",
 * "down", // "percent", 3.0 // )); // } while (canScrollMore);
 * 
 * }
 * 
 * public void scrollToText(String text) { driver.findElement(AppiumBy.
 * androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""
 * + text + "\"));"));
 * 
 * }
 * 
 * public void swipeAction(WebElement element, String direction) {
 * ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture",
 * ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(),
 * "direction", direction, "percent", 0.75)); }
 * 
 * }
 */




package com.pageobjects.utils;

import java.util.Set;

//import org.openqa.selenium.ContextAware;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions {

    AndroidDriver driver;

    public AndroidActions(AndroidDriver driver) {
        this.driver = driver;
    }

    public Double getFormattedAmount(String amount) {
        Double price = Double.parseDouble(amount.substring(1));
        return price;
    }

    public void longPressAction(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 2000));
    }

    public void scrollToEndAction() {

        // Type 1: Scroll until a known element is visible
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));

        // Type 2: Scroll dynamically without knowing target
        /*
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                "left", 100,
                "top", 100,
                "width", 200,
                "height", 200,
                "direction", "down",
                "percent", 3.0
            ));
        } while (canScrollMore);
        */
    }

    public void scrollToText(String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"));
    }

    public void swipeAction(WebElement element, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", 0.75));
    }

    public void switchContext(String contextName) {
        try {
            Set<String> contexts = driver.getContextHandles();
            System.out.println("Available contexts: " + contexts);
            driver.context(contextName); // ✅ No cast needed
            System.out.println("Switched to context: " + contextName);
        } catch (Exception e) {
            System.err.println("Unable to switch context: " + e.getMessage());
        }
    }

}
