package com.example.theinternet.pages; 

import org.openqa.selenium.WebDriver;
import com.example.theinternet.pageobjects.CheckboxesPageObjects;

public class CheckboxesPage extends BasePage {
    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToCheckboxesPage() {
        navigateTo("/checkboxes");
    }

    public String getHeadingText() {
        return getText(CheckboxesPageObjects.HEADING);
    }

    public void clickCheckbox1() {
        click(CheckboxesPageObjects.CHECKBOX_1);
    }

    public void clickCheckbox2() {
        click(CheckboxesPageObjects.CHECKBOX_2);
    }

    public boolean isCheckbox1Selected() {
        return driver.findElement(CheckboxesPageObjects.CHECKBOX_1).isSelected();
    }

    public boolean isCheckbox2Selected() {
        return driver.findElement(CheckboxesPageObjects.CHECKBOX_2).isSelected();
    }

}
