
package stepdefinitions;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FooterPage;
import utils.ConfigReader;
import utils.LogsFactory;

public class FooterSteps {

    private WebDriver driver;
    private FooterPage footer;
    private Logger logger=LogsFactory.getLogger(FooterSteps.class);

    @Given("user navigates to IPL website")
    public void navigateToPage() {

        logger.info("Navigating to IPL homepage");

        driver=DriverFactory.getDriver();
        
        footer=new FooterPage(driver);
    }

    @When("user scrolls to the bottom of the page")
    public void scrollToBottom() {

        logger.info("Scrolling to the bottom of the IPL homepage");

        footer.scrollToBottom();
    }

    @Then("user verifies all footer sections are displayed")
    public void verifyFooterSections() {

        logger.info("Verifying all footer sections");

        String secNames[]= {"TEAM","ABOUT","GUIDELINES","CONTACT"};

        List<String> al=new ArrayList<>();

        for(String secName:secNames) {

            if(!footer.isSectionDisplayed(secName)) {
                al.add(secName);
            }
        }

        if(al.size()==0) {
            logger.info("All footer sections are displayed");
            Assert.assertTrue(true);
        }
        else {
            logger.error("Footer sections missing: "+String.join(", ",al));
            Assert.fail("Footer links are missing in: "+String.join(", ",al));
        }
    }
}
