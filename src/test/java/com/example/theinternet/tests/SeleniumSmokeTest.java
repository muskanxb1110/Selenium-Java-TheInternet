package com.example.theinternet.tests;

import com.example.theinternet.pages.BasePage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SeleniumSmokeTest extends BaseTest {

    @Test
    void opensSeleniumHomePage() {
        BasePage page = new BasePage(driver);
        page.navigateTo("/");

        assertTrue(driver.getTitle().contains("The Internet"));
    }
}