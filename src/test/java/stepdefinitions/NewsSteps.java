
package stepdefinitions;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import drivers.DriverFactory;
import pages.NewsPage;
import utils.LogsFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class NewsSteps {

    private WebDriver driver;
    private NewsPage news;

    private Logger logger=LogsFactory.getLogger(NewsSteps.class);

    @Given("user navigates to IPL News section")
    public void navigateToNewsSection() {

        logger.info("Navigating to IPL News section");

        driver=DriverFactory.getDriver();

        news=new NewsPage(driver);
    }

    @When("user opens the Auction 2026 news article")
    public void openAuction2026Article() {

        logger.info("Opening Auction 2026 news article");

        news.openAuction2026Article();
    }

    @Then("user verifies Auction 2026 article is displayed")
    public void verifyAuction2026Article() {

        logger.info("Verifying Auction 2026 news article");

        Assert.assertTrue(
                news.isAuction2026ArticleDisplayed(),
                "Auction 2026 news article is not displayed"
        );

        logger.info("Auction 2026 news article verified successfully");
    }
}
