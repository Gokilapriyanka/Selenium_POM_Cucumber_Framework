package stepdefinition;

import base.com.Base;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import page.com.Login;
import page.com.Search;
import org.testng.Assert;

public class LoginSearchSteps extends Base {

    Login login;
    Search search;

    @When("user logs in")
    public void user_logs_in() {

        launchBrowser("firefox");
        launchUrl("https://sauce-demo.myshopify.com/");

        login = new Login(driver);
        login.clickLoginFromHome();
        login.login("gokspriya3@gmail.com", "Goks3@123");
    }

    @When("user clicks on search")
    public void user_clicks_on_search() {
        search = new Search(driver);
        search.clickSearch();
    }

    @Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(search.isSearchPageDisplayed());
        quitBrowser();
    }
}

