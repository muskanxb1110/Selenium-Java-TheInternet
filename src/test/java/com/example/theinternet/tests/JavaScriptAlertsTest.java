package com.example.theinternet.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.theinternet.pages.JavaScriptAlertsPage;

public class JavaScriptAlertsTest extends BaseTest {
    
    @Test
    public void testJavaScriptAlerts() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver);
        
        // navigate to javascript alerts page 
        page.navigateToJSAlertsPage();

        // verify page loaded successfully
        assertEquals("JavaScript Alerts", page.getHeadingText(), "Page heading does not match");

        // verify js alert is handled
        page.clickJSAlertButton();
        assertEquals("I am a JS Alert", page.getAlertText(), "Alert text does not match");
        page.acceptAlert();
        assertEquals("You successfully clicked an alert", page.getResultText(), "Result text after alert does not match");

        // verify js confirm - ok is handled
        page.clickJSConfirmButton();
        assertEquals("I am a JS Confirm", page.getAlertText(), "Confirm text does not match");
        page.acceptAlert();
        assertEquals("You clicked: Ok", page.getResultText(), "Result text after confirm does not match");

        // verify js confirm - cancel is handled
        page.clickJSConfirmButton();
        assertEquals("I am a JS Confirm", page.getAlertText(), "Confirm text does not match");
        page.dismissAlert();
        assertEquals("You clicked: Cancel", page.getResultText(), "Result text after cancel confirm does not match");

        // verify js prompt is accepted
        page.clickJSPromptButton();
        assertEquals("I am a JS prompt", page.getAlertText(), "Prompt text does not match");
        page.sendTextToAlert("Testing JavaScript Alerts Page");
        page.acceptAlert();
        assertEquals("You entered: Testing JavaScript Alerts Page", page.getResultText(), "Result text after prompt does not match");

    }
}
