package com.poornima.qa.tests;
import com.poornima.qa.TestComponents.BaseTest;
import com.poornima.qa.pageobjects.FileUploadPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
public class FileUploadTest extends BaseTest {
    @Test(groups = {"regression"})
    public void uploadSampleFile() {
        driver.get(prop.getProperty("theInternetUrl") + "upload");
        String path = new File("src/test/resources/upload/sample.txt").getAbsolutePath();
        Assert.assertEquals(new FileUploadPage(driver).uploadFile(path), "sample.txt");
    }
}
