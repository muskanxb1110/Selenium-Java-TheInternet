package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class CheckboxesPageObjects {
    public static final By HEADING = By.xpath("//h3[text()='Checkboxes']");
    public static final By CHECKBOX_1 = By.cssSelector("input[type='checkbox']:nth-of-type(1)");
    public static final By CHECKBOX_2 = By.cssSelector("input[type='checkbox']:nth-of-type(2)");
}
