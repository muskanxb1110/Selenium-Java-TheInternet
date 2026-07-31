package com.example.theinternet.pages;

import org.openqa.selenium.WebDriver;

import com.example.theinternet.pageobjects.DropdownPageObjects;

public class DropdownPage extends BasePage {
    public DropdownPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToDropdownPage() {
        navigateTo("/dropdown");
    }

    public String getHeadingText() {
        return getText(DropdownPageObjects.HEADING);
    }

    public boolean isDropdownPresent() {
        return isElementPresent(DropdownPageObjects.DROPDOWN);
    }

    public void selectDropdownOption(String option) {
        selectByVisibleText(DropdownPageObjects.DROPDOWN, option);
    }
    
    public boolean isOptionSelected(String option) {
        return getSelectedOptionText(DropdownPageObjects.DROPDOWN).equals(option);
    }

}
