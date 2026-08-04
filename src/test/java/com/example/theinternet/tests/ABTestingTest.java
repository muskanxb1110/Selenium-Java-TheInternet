package com.example.theinternet.tests;

import com.example.theinternet.pages.ABTestingPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ABTestingTest extends BaseTest {
    
    @Test
    public void testABTesting() {
        ABTestingPage page = new ABTestingPage(driver);
        
        // navigate to ab testing page
        page.navigateToABTestingPage();

        // verify page loaded successfully
        String heading = page.getHeadingText();
        System.out.println("A/B Testing heading was: " + heading);

        assertTrue(
            heading.equals("A/B Test Control") || heading.equals("A/B Test Variation 1"),
            "Heading should be either 'A/B Test Control' or 'A/B Test Variation 1', but was: " + heading
        );

        // verify expected page content is present
        assertTrue(page.getBodyText().contains("Also known as split testing"), "Page body does not match");
    }
}
