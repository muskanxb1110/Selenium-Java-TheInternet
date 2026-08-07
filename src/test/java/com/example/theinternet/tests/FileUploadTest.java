package com.example.theinternet.tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.theinternet.pages.FileUploadPage;

public class FileUploadTest extends BaseTest {
    
    @Test
    public void testFileUpload() {
        FileUploadPage page = new FileUploadPage(driver);

        // navigate to file upload page
        page.navigateToFileUploadPage();

        // verify file uploader heading & body
        assertEquals("File Uploader", page.getUploaderHeadingText(), "Page heading does not match");
        assertTrue(page.getUploaderBodyText().contains("Choose a file on your system"), "Page body does not match");
        
        // upload file through file input
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test-files/The Internet File Uploader.pdf";
        page.chooseFile(filePath);

        // click upload
        page.uploadFile();

        // verify file uploaded
        assertEquals("File Uploaded!", page.getUploadedHeadingText(), "Page heading does not match");
        assertEquals("The Internet File Uploader.pdf", page.getUploadedFileName(), "File name does not match");
    }
}
