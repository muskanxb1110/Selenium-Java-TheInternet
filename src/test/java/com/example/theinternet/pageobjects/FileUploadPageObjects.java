package com.example.theinternet.pageobjects;

import org.openqa.selenium.By;

public class FileUploadPageObjects {
    public static final By UPLOADER_HEADING = By.xpath("//h3[text()='File Uploader']");
    public static final By UPLOADER_BODY = By.xpath("//p[contains(text(),'Choose a file on your system')]");
    public static final By FILE_INPUT = By.id("file-upload");
    public static final By UPLOAD_BUTTON = By.id("file-submit");
    public static final By UPLOADED_HEADING = By.xpath("//h3[text()='File Uploaded!']");
    public static final By UPLOADED_FILE_NAME = By.id("uploaded-files");
}
