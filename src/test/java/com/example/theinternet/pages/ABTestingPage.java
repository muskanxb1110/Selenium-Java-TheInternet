package com.example.theinternet.pages;

import org.openqa.selenium.WebDriver;

import com.example.theinternet.pageobjects.ABTestingPageObjects;

public class ABTestingPage extends BasePage {
    public ABTestingPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToABTestingPage() {
        navigateTo("/abtest");
    }

    public String getHeadingText() {
        return getText(ABTestingPageObjects.HEADING);
    }

    public boolean isBodyPresent() {
        return isElementPresent(ABTestingPageObjects.BODY);
    }

    public String getBodyText() {
        return getText(ABTestingPageObjects.BODY);
    }

}
