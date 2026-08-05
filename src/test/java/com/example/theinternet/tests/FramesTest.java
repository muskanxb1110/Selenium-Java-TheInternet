package com.example.theinternet.tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.example.theinternet.pages.FramesPage;
import org.junit.jupiter.api.Test;

public class FramesTest extends BaseTest {
    
    @Test
    public void testFrames() {
        FramesPage page = new FramesPage(driver);
        
        // navigate to iframes page
        page.navigateToIFramesPage();

        // verify page loaded successfully
        assertEquals("An iFrame containing the TinyMCE WYSIWYG Editor", page.getHeadingText(), "Page heading does not match");

        // verify pop up loaded successfully
        assertTrue(page.isPopUpVisible(), "Read-only popup is not visible");

        // close the pop up
        page.closeReadOnlyPopup();
        assertFalse(page.isPopUpVisible(), "Read-only popup was not closed");
        assertTrue(page.isBoldButtonPresent(), "Bold button is not visible");
        
        // switch into iframe
        page.switchToEditorFrame();

        // verify the editor
        assertTrue(page.isEditorPresent(), "iFrame editor is not present");
        assertEquals("Your content goes here.", page.getEditorText(), "iFrame editor content does not match expected");

        // switch back to default
        page.switchToMainContent();
    }
}
