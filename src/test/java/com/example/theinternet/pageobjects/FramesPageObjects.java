package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class FramesPageObjects {
    public static final By IFRAME_HEADING = By.xpath("//h3[text() = 'An iFrame containing the TinyMCE WYSIWYG Editor']");
    public static final By IFRAME_EDITOR_FRAME = By.id("mce_0_ifr");
    public static final By IFRAME_READ_ONLY_POPUP = By.cssSelector(".tox-notification.tox-notification--in.tox-notification--warning");
    public static final By IFRAME_POPUP_CLOSE_BUTTON = By.cssSelector("button.tox-notification__dismiss");
    public static final By IFRAME_BOLD_BUTTON = By.cssSelector("button[aria-label='Bold']");
    public static final By IFRAME_EDITOR_BODY = By.id("tinymce");
    public static final By NESTED_TOP_FRAME = By.name("frame-top");
    public static final By NESTED_LEFT_FRAME = By.name("frame-left");
    public static final By NESTED_MIDDLE_FRAME = By.name("frame-middle");
    public static final By NESTED_RIGHT_FRAME = By.name("frame-right");
    public static final By NESTED_BOTTOM_FRAME = By.name("frame-bottom");
    public static final By NESTED_FRAME_BODY = By.tagName("body");
}