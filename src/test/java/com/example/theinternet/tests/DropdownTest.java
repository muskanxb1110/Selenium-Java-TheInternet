package com.example.theinternet.tests;

import com.example.theinternet.pages.DropdownPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DropdownTest extends BaseTest {
    
    @Test
    public void testDropdown() {
        DropdownPage page = new DropdownPage(driver);
        
        // navigate to dropdown page
        page.navigateToDropdownPage();

        // verify page loaded
        assertEquals("Dropdown List", page.getHeadingText(), "Page heading does not match");
    
        // verify dropdown element exists
        assertTrue(page.isDropdownPresent(), "Dropdown is not present");

        // verify default selection is Please select an option
        assertTrue(page.isOptionSelected("Please select an option"), "Default option was not selected");

        // select option 1
        page.selectDropdownOption("Option 1"); 

        // verify option 1 is selected
        assertTrue(page.isOptionSelected("Option 1"), "Option 1 was not selected");

        // select option 2 
        page.selectDropdownOption("Option 2"); 

        // verify option 2 is selected
        assertTrue(page.isOptionSelected("Option 2"), "Option 2 was not selected");

    }
}