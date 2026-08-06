package com.example.theinternet.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.example.theinternet.pages.FramesPage;

public class FramesTest extends BaseTest {
    
    @Test
    public void testIFrameEditor() {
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

    @Test
    public void testNestedFrames() {
        FramesPage page = new FramesPage(driver);

        // navigate to nested frames page
        page.navigateToNestedFramesPage();

        // switch to top frame
        page.switchToTopFrame();

        // switch to left frame & verify
        page.switchToLeftFrame();
        assertEquals("LEFT", page.getFrameText(), "Left Frame body text does not match");

        // return back to main content & top frame
        page.returnToTopFrame();

        // switch to middle frame & verify
        page.switchToMiddleFrame();
        assertEquals("MIDDLE", page.getFrameText(), "Middle Frame body text does not match");

        // return back to main content & top frame
        page.returnToTopFrame();

        // switch to right frame & verify
        page.switchToRightFrame();
        assertEquals("RIGHT", page.getFrameText(), "Right Frame body text does not match");

        // return back to main content
        page.switchToMainContent();

        // switch to bottom frame & verify
        page.switchToBottomFrame();
        assertEquals("BOTTOM", page.getFrameText(), "Bottom Frame body text does not match");

        // switch back to default
        page.switchToMainContent();
    }
}
