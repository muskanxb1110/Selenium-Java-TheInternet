package com.example.theinternet.pages;

import org.openqa.selenium.WebDriver;

import com.example.theinternet.pageobjects.FramesPageObjects;

public class FramesPage extends BasePage {
    public FramesPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToIFramesPage() {
        navigateTo("/iframe");
    }

    public String getHeadingText() {
        return getText(FramesPageObjects.IFRAME_HEADING);
    }

    public Boolean isPopUpVisible() {
        return isElementPresent(FramesPageObjects.IFRAME_READONLYPOPUP);
    }

    public void closeReadOnlyPopup() {
        click(FramesPageObjects.IFRAME_POPUPCLOSEBUTTON);
    }

    public boolean isBoldButtonPresent() {
        return isElementPresent(FramesPageObjects.IFRAME_BOLDBUTTON);
    }

    public void switchToEditorFrame() {
        switchToFrame(FramesPageObjects.IFRAME_EDITOR_FRAME);
    }

    public boolean isEditorPresent() {
        return isElementPresent(FramesPageObjects.IFRAME_EDITOR_BODY);
    }

    public String getEditorText() {
        return getText(FramesPageObjects.IFRAME_EDITOR_BODY);
    }

    public void switchToMainContent() {
        switchToDefaultContent();
    }
}
