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

    public boolean isPopUpVisible() {
        return isElementPresent(FramesPageObjects.IFRAME_READ_ONLY_POPUP);
    }

    public void closeReadOnlyPopup() {
        click(FramesPageObjects.IFRAME_POPUP_CLOSE_BUTTON);
    }

    public boolean isBoldButtonPresent() {
        return isElementPresent(FramesPageObjects.IFRAME_BOLD_BUTTON);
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

    public void navigateToNestedFramesPage() {
        navigateTo("/nested_frames");
    }

    public void switchToTopFrame() {
        switchToFrame(FramesPageObjects.NESTED_TOP_FRAME);
    }

    public void returnToTopFrame() {
        switchToMainContent();
        switchToTopFrame();
    }

    public void switchToLeftFrame() {
        switchToFrame(FramesPageObjects.NESTED_LEFT_FRAME);
    }

    public void switchToMiddleFrame() {
        switchToFrame(FramesPageObjects.NESTED_MIDDLE_FRAME);
    }

    public void switchToRightFrame() {
        switchToFrame(FramesPageObjects.NESTED_RIGHT_FRAME);
    }

    public void switchToBottomFrame() {
        switchToFrame(FramesPageObjects.NESTED_BOTTOM_FRAME);
    }

    public String getFrameText() {
        return getText(FramesPageObjects.NESTED_FRAME_BODY);
    }

}
