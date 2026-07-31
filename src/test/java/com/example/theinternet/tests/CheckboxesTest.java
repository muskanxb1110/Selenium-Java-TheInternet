package com.example.theinternet.tests; 

import com.example.theinternet.pages.CheckboxesPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CheckboxesTest extends BaseTest {
    
    @Test
    public void testCheckboxes() {
        CheckboxesPage page = new CheckboxesPage(driver);

        // navigate to checkbox page
        page.navigateToCheckboxesPage();

        // verify page loaded
        assertTrue(page.getHeadingText().contains("Checkboxes"), "Page heading does not match");

        // verify checkbox 1 is not selected
        assertFalse(page.isCheckbox1Selected(), "Checkbox 1 should not be selected initially");

        // verify checkbox 2 is selected initially
        assertTrue(page.isCheckbox2Selected(), "Checkbox 2 should be selected initially");

        // click checkbox 1
        page.clickCheckbox1();
        assertTrue(page.isCheckbox1Selected(), "Checkbox 1 should be selected after clicking");

        // un-click checkbox 2
        page.clickCheckbox2();
        assertFalse(page.isCheckbox2Selected(), "Checkbox 2 should be unselected after clicking");
    }
}
