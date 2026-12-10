package com.poornima.qa.steps;

import com.poornima.qa.pages.PracticeFormPage;
import com.poornima.qa.utils.Config;
import com.poornima.qa.utils.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class FormSteps {

    private PracticeFormPage formPage;

    @Given("I am on the practice form page")
    public void i_am_on_the_practice_form_page() {
        DriverFactory.getDriver().get(Config.DEMOQA_URL);
        formPage = new PracticeFormPage();
    }

    @When("I fill in the practice form")
    public void i_fill_in_the_practice_form(DataTable formData) {
        Map<String, String> data = formData.asMap(String.class, String.class);
        formPage.fillForm(
                data.get("firstName"),
                data.get("lastName"),
                data.get("email"),
                data.get("gender"),
                data.get("mobile"));
    }

    @When("I submit the practice form")
    public void i_submit_the_practice_form() {
        formPage.submit();
    }

    @Then("the confirmation modal title should be {string}")
    public void the_confirmation_modal_title_should_be(String expectedTitle) {
        Assert.assertEquals(formPage.getConfirmationModalTitle(), expectedTitle);
    }
}
