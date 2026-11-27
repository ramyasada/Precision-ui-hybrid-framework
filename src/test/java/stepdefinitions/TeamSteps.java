package stepdefinitions;

import java.util.ArrayList;

import java.util.List;

import java.util.Map;

import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;

import drivers.DriverFactory;

import io.cucumber.java.en.Given;

import io.cucumber.java.en.When;

import io.cucumber.java.en.Then;

import pages.TeamPage;

import utils.ConfigReader;

import utils.LogsFactory;

import utils.TeamData;

public class TeamSteps {

    private WebDriver driver;

    private TeamPage team;

    private Logger logger=LogsFactory.getLogger(TeamSteps.class);

    @Given("user navigates to IPL website for team verification")

    public void navigateToIPLWebsite() {

        logger.info("Navigating to IPL website");

        driver=DriverFactory.getDriver();

        team=new TeamPage(driver);

    }

    @When("user clicks on the Teams tab")

    public void clickTeamsTab() {

        logger.info("Clicking on Teams tab");

        team.clickTeamsTab();

        team.acceptCookiesIfPresent();

    }



@Then("user verifies all team logos and championship winning years")

public void verifyTeamDetails() {

    logger.info("Verifying all team logos and championship winning years");

    Map<String,String[]> teams=TeamData.getTeamDetails();

    List<String> errors=new ArrayList<>();

    int totalLogos=team.getTotalTeamLogos();

    logger.info("Total team logos found: "+totalLogos);

    if(totalLogos!=10) {

        errors.add("Expected 10 team logos but found "+totalLogos);

    }

    for(Map.Entry<String,String[]> entry:teams.entrySet()) {

        String teamName=entry.getKey();

        String expectedYears[]=entry.getValue();

        logger.info("Verifying team: "+teamName);

        try {

            boolean logoDisplayed=team.isTeamLogoDisplayed(teamName);

            if(!logoDisplayed) {

                errors.add(teamName+" - Team logo is not displayed");

                continue;

            }

            logger.info(teamName+" logo is displayed");

            String actualYears=team.inspectTeamDetailsPage(teamName);

            for(String year:expectedYears) {

                if(!actualYears.contains(year)) {

                    errors.add(teamName+" - Missing championship year: "+year);

                }

                else {

                    logger.info(teamName+" - Championship year verified: "+year);

                }

            }

        }

        catch(Exception e) {

            logger.error("Error verifying team: "+teamName,e);

            errors.add(teamName+" - "+e.getMessage());

        }

    }

    if(errors.isEmpty()) {

        logger.info("All team logos and championship years verified successfully");

        Assert.assertTrue(true);

    }

    else {

        logger.error("Team verification failures: "+String.join(", ",errors));

        Assert.fail("Team verification failed: "+String.join(", ",errors));

    }

}

}