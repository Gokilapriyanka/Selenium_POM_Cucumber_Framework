package stepdefinition;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

import Page.LoginPage;
import Page.SearchPage;
import base.BaseFile;

public class LoginSearchStep extends BaseFile {

    LoginPage loginPage;
    SearchPage SearchPage;

    @When("user logs in")
    public void user_logs_in() {

        launchBrowser("firefox");
        launchUrl("https://sauce-demo.myshopify.com/");

        loginPage = new LoginPage(driver);
        loginPage.clickLoginFromHome();
        loginPage.login("sugavan10@gmail.com", "qwer1234");
    }

    @When("user clicks on search")
    public void user_clicks_on_search() {
        SearchPage = new SearchPage(driver);
        SearchPage.clickSearch();
    }

    @Then("search results are displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(SearchPage.isSearchPageDisplayed());
        quitBrowser();
    }
}