package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class FramesPageObjects {
    public static final By IFRAME_HEADING = By.xpath("//h3[text() = 'An iFrame containing the TinyMCE WYSIWYG Editor']");
    public static final By IFRAME_EDITOR_FRAME = By.id("mce_0_ifr");
    public static final By IFRAME_READONLYPOPUP = By.cssSelector(".tox-notification.tox-notification--in.tox-notification--warning");
    public static final By IFRAME_POPUPCLOSEBUTTON = By.cssSelector("button.tox-notification__dismiss");
    public static final By IFRAME_BOLDBUTTON = By.cssSelector("button[aria-label='Bold']");
    public static final By IFRAME_EDITOR_BODY = By.id("tinymce");
}