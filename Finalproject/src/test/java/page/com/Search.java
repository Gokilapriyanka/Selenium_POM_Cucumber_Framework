package page.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Search {
	
	WebDriver driver;

	public Search(WebDriver driver) {
	    this.driver = driver;
	}

    

    By searchButton = By.xpath("//a[contains(@href,'/search') and normalize-space()='Search']");
    By searchResultHeader = By.xpath("//h1[contains(text(),'Search')]");

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public boolean isSearchPageDisplayed() {
        return driver.findElement(searchResultHeader).isDisplayed();
    }
}


