package com.example.theinternet.pages;

import org.openqa.selenium.WebDriver;

import com.example.theinternet.pageobjects.FileUploadPageObjects;

public class FileUploadPage extends BasePage {
    public FileUploadPage(WebDriver driver) {
        super(driver);
    }
    
    public void navigateToFileUploadPage() {
        navigateTo("/upload");
    }

    public String getUploaderHeadingText() {
        return getText(FileUploadPageObjects.UPLOADER_HEADING);
    }

    public String getUploaderBodyText() {
        return getText(FileUploadPageObjects.UPLOADER_BODY);
    }
    
    public void chooseFile(String filePath) {
        sendKeys(FileUploadPageObjects.FILE_INPUT, filePath);
    }

    public void uploadFile() {
        click(FileUploadPageObjects.UPLOAD_BUTTON);
    }

    public String getUploadedHeadingText() {
        return getText(FileUploadPageObjects.UPLOADED_HEADING);
    }

    public String getUploadedFileName() {
        return getText(FileUploadPageObjects.UPLOADED_FILE_NAME);
    }
}
