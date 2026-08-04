package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class JavaScriptAlertsPageObjects {
    public static final By HEADING = By.xpath("//h3[text()='JavaScript Alerts']");
    public static final By JS_ALERT_BUTTON = By.cssSelector("button[onclick='jsAlert()']");
    public static final By JS_CONFIRM_BUTTON = By.cssSelector("button[onclick='jsConfirm()']");
    public static final By JS_PROMPT_BUTTON = By.cssSelector("button[onclick='jsPrompt()']");
    public static final By RESULT_TEXT = By.id("result");
}
