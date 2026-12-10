package com.poornima.qa.steps;

import com.poornima.qa.pages.DynamicLoadingPage;
import com.poornima.qa.pages.FileUploadPage;
import com.poornima.qa.pages.InternetCheckboxesPage;
import com.poornima.qa.pages.InternetDropdownPage;
import com.poornima.qa.utils.Config;
import com.poornima.qa.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.File;

public class InternetSteps {

    private InternetDropdownPage dropdownPage;
    private InternetCheckboxesPage checkboxesPage;
    private DynamicLoadingPage dynamicLoadingPage;
    private FileUploadPage fileUploadPage;

    @Given("I am on the dropdown page")
    public void i_am_on_the_dropdown_page() {
        DriverFactory.getDriver().get(Config.INTERNET_URL + "/dropdown");
        dropdownPage = new InternetDropdownPage();
    }

    @When("I select option {string} from the dropdown")
    public void i_select_option_from_the_dropdown(String optionValue) {
        dropdownPage.selectOption(optionValue);
    }

    @Then("the selected option should be {string}")
    public void the_selected_option_should_be(String expectedOption) {
        Assert.assertEquals(dropdownPage.getSelectedOption(), expectedOption);
    }

    @Given("I am on the checkboxes page")
    public void i_am_on_the_checkboxes_page() {
        DriverFactory.getDriver().get(Config.INTERNET_URL + "/checkboxes");
        checkboxesPage = new InternetCheckboxesPage();
    }

    @When("I check both checkboxes")
    public void i_check_both_checkboxes() {
        if (!checkboxesPage.isChecked(1)) {
            checkboxesPage.toggleCheckbox(1);
        }
        if (!checkboxesPage.isChecked(2)) {
            checkboxesPage.toggleCheckbox(2);
        }
    }

    @When("I uncheck the first checkbox")
    public void i_uncheck_the_first_checkbox() {
        if (checkboxesPage.isChecked(1)) {
            checkboxesPage.toggleCheckbox(1);
        }
    }

    @Then("checkbox {int} should be checked")
    public void checkbox_should_be_checked(int index) {
        Assert.assertTrue(checkboxesPage.isChecked(index), "Checkbox " + index + " is not checked");
    }

    @Then("checkbox {int} should not be checked")
    public void checkbox_should_not_be_checked(int index) {
        Assert.assertFalse(checkboxesPage.isChecked(index), "Checkbox " + index + " is still checked");
    }

    @Given("I am on the dynamic loading page")
    public void i_am_on_the_dynamic_loading_page() {
        DriverFactory.getDriver().get(Config.INTERNET_URL + "/dynamic_loading");
        dynamicLoadingPage = new DynamicLoadingPage();
    }

    @When("I open dynamic loading example {int}")
    public void i_open_dynamic_loading_example(int exampleNumber) {
        if (exampleNumber == 1) {
            dynamicLoadingPage.openExample1();
        } else {
            dynamicLoadingPage.openExample2();
        }
    }

    @When("I click Start")
    public void i_click_start() {
        dynamicLoadingPage.clickStart();
    }

    @Then("I should see the text {string} after loading")
    public void i_should_see_the_text_after_loading(String expectedText) {
        Assert.assertEquals(dynamicLoadingPage.getLoadedText(), expectedText);
    }

    @Then("I should see the text {string} once it renders")
    public void i_should_see_the_text_once_it_renders(String expectedText) {
        Assert.assertEquals(dynamicLoadingPage.waitForHello(), expectedText);
    }

    @Given("I am on the file upload page")
    public void i_am_on_the_file_upload_page() {
        DriverFactory.getDriver().get(Config.INTERNET_URL + "/upload");
        fileUploadPage = new FileUploadPage();
    }

    @When("I upload the file {string}")
    public void i_upload_the_file(String relativePath) {
        File file = new File(relativePath);
        fileUploadPage.uploadFile(file.getAbsolutePath());
    }

    @Then("the uploaded file name should be {string}")
    public void the_uploaded_file_name_should_be(String expectedFileName) {
        Assert.assertEquals(fileUploadPage.getUploadedFileName(), expectedFileName);
    }
}
