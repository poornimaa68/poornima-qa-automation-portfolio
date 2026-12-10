package com.poornima.qa.tests;

import com.poornima.qa.base.BaseTest;
import com.poornima.qa.pages.FileUploadPage;
import com.poornima.qa.utils.Config;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadTests extends BaseTest {

    @Test(groups = "regression")
    public void uploadSampleFile() {
        driver.get(Config.INTERNET_URL + "/upload");

        // resolve against the project root so the test works from any working directory
        Path filePath = Paths.get("src/test/resources/upload/sample.txt").toAbsolutePath();

        FileUploadPage uploadPage = new FileUploadPage(driver);
        uploadPage.uploadFile(filePath.toString());

        Assert.assertEquals(uploadPage.getUploadedFileName(), "sample.txt");
    }
}
