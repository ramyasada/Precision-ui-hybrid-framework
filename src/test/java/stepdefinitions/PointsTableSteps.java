
package stepdefinitions;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import drivers.DriverFactory;
import pages.PointsTablePage;
import utils.LogsFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class PointsTableSteps {

    private WebDriver driver;
    private PointsTablePage points;
    private Logger logger=LogsFactory.getLogger(PointsTableSteps.class);

    @Given("user navigates to IPL website for points table verification")
    public void navigateToIPLWebsite() {

        logger.info("Navigating to IPL website");

        driver=DriverFactory.getDriver();


        points=new PointsTablePage(driver);
    }

    @When("user opens the Points Table page")
    public void openPointsTable() {

        logger.info("Opening Points Table page");

        points.openPointsTable();
    }

    @Then("user verifies the rank 1 team name matches played and points")
    public void verifyPointsTable() {

        logger.info("Verifying rank 1 team details");

        int rank=points.getTop1Rank();
        String teamName=points.getTop1Team();
        int matches=points.getTop1PlayedMatches();
        int pointsValue=points.getTop1Points();

        logger.info("Rank: "+rank);
        logger.info("Team Name: "+teamName);
        logger.info("Matches Played: "+matches);
        logger.info("Points: "+pointsValue);

        Assert.assertEquals(rank,1,"First row is not rank 1");

        Assert.assertFalse(
                teamName==null || teamName.trim().isEmpty(),
                "Rank 1 team name is empty"
        );

        Assert.assertTrue(
                matches>0,
                "Matches played value is invalid"
        );

        Assert.assertTrue(
                pointsValue>=0,
                "Points value is invalid"
        );

        logger.info("Rank 1 team details verified successfully");
    }
}
