package com.example.theinternet.pages;

import org.openqa.selenium.WebDriver;

import com.example.theinternet.pageobjects.JavaScriptAlertsPageObjects;

public class JavaScriptAlertsPage extends BasePage {
    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToJSAlertsPage() {
        navigateTo("/javascript_alerts");
    }

    public String getHeadingText() {
        return getText(JavaScriptAlertsPageObjects.HEADING);
    }

    public boolean areButtonsPresent() {
        return isElementPresent(JavaScriptAlertsPageObjects.JS_ALERT_BUTTON)
                && isElementPresent(JavaScriptAlertsPageObjects.JS_CONFIRM_BUTTON)
                && isElementPresent(JavaScriptAlertsPageObjects.JS_PROMPT_BUTTON);
    }

    public void clickJSAlertButton() {
        click(JavaScriptAlertsPageObjects.JS_ALERT_BUTTON);
    }

    public void clickJSConfirmButton() {
        click(JavaScriptAlertsPageObjects.JS_CONFIRM_BUTTON);
    }

    public void clickJSPromptButton() {
        click(JavaScriptAlertsPageObjects.JS_PROMPT_BUTTON);
    }

    public String getResultText() {
        return getText(JavaScriptAlertsPageObjects.RESULT_TEXT);
    }

}
