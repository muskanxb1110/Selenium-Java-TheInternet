package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class ABTestingPageObjects {
    public static final By HEADING = By.xpath("//h3[text()='A/B Test Variation 1']");
    public static final By BODY = By.cssSelector("#content p");
}
