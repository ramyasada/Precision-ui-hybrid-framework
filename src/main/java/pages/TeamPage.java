package pages;

import java.util.HashSet;

import java.util.List;

import java.util.Set;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;

import utils.WaitUtil;

public class TeamPage {

    private WebDriver driver;

    private Actions actions;

    // Locators

    private By teamsTab=By.xpath("//a[normalize-space()='Teams']");

    private By teamLogos=By.cssSelector("img[data-testid='teams-card-logo']");

    private By cookieAccept=By.xpath("//button[contains(.,'Accept All Cookies')]");

    public TeamPage(WebDriver driver) {

        this.driver=driver;

        actions=new Actions(driver);

    }

    public void clickTeamsTab() {

        WaitUtil.getWebDriverWait(15)

                .until(ExpectedConditions.elementToBeClickable(teamsTab)).click();

        WaitUtil.getWebDriverWait(15)

                .until(ExpectedConditions.numberOfElementsToBeMoreThan(teamLogos,0));

    }

    public void acceptCookiesIfPresent() {

        try {

            WebElement acceptBtn=WaitUtil.getWebDriverWait(5)

                    .until(ExpectedConditions.elementToBeClickable(cookieAccept));

            acceptBtn.click();

        }

        catch(Exception e) {

            System.out.println("Cookie popup not present");

        }

    }

    public boolean isTeamLogoDisplayed(String teamName) {

        By logoLocator=By.cssSelector(

                "img[data-testid='teams-card-logo'][alt='"+teamName+"']"

        );

        List<WebElement> logos=driver.findElements(logoLocator);

        for(WebElement logo:logos) {

            if(logo.isDisplayed()) {

                return true;

            }

        }

        return false;

    }

    public void hoverOnTeamLogo(String teamName) {

        By logoLocator=By.cssSelector(

                "img[data-testid='teams-card-logo'][alt='"+teamName+"']"

        );

        List<WebElement> logos=driver.findElements(logoLocator);

        for(WebElement logo:logos) {

            if(logo.isDisplayed()) {

                actions.moveToElement(logo).perform();

                return;

            }

        }

        throw new RuntimeException("Visible logo not found for "+teamName);

    }



public String hoverAndExtractTextOnTeam(String teamName) {

    By logoLocator=By.cssSelector(

            "img[data-testid='teams-card-logo'][alt='"+teamName+"']"

    );

    List<WebElement> logos=driver.findElements(logoLocator);

    WebElement visibleLogo=null;

    for(WebElement logo:logos) {

        if(logo.isDisplayed()) {

            visibleLogo=logo;

            break;

        }

    }

    if(visibleLogo==null) {

        throw new RuntimeException("Visible logo not found for "+teamName);

    }

    actions.moveToElement(visibleLogo)

           .pause(java.time.Duration.ofSeconds(2))

           .perform();

    WebElement teamCard=visibleLogo.findElement(

            By.xpath("./ancestor::a[starts-with(@data-testid,'team-link-')]")

    );

    System.out.println("\n========== "+teamName+" ==========");

    System.out.println("TEAM CARD TEXT: "+teamCard.getText());

    System.out.println("TEAM CARD HTML: "+teamCard.getAttribute("outerHTML"));

    System.out.println("\nPARENT HTML:");

    WebElement parent=teamCard.findElement(By.xpath(".."));

    System.out.println(parent.getAttribute("outerHTML"));

    return teamCard.getText();

}

    public int getTotalTeamLogos() {

        Set<String> teamNames=new HashSet<>();

        for(WebElement logo:driver.findElements(teamLogos)) {

            teamNames.add(logo.getAttribute("alt"));

        }

        return teamNames.size();

    }



public String inspectTeamDetailsPage(String teamName) {

    String teamSlug=teamName.toLowerCase().replace(" ","-");

    By teamCardLocator=By.cssSelector(

            "a[data-testid='team-link-"+teamSlug+"']"

    );

    List<WebElement> teamCards=driver.findElements(teamCardLocator);

    WebElement visibleCard=null;

    for(WebElement card:teamCards) {

        if(card.isDisplayed()) {

            visibleCard=card;

            break;

        }

    }

    if(visibleCard==null) {

        throw new RuntimeException("Team card not found for "+teamName);

    }

    ((org.openqa.selenium.JavascriptExecutor)driver)

            .executeScript("arguments[0].scrollIntoView({block:'center'});",visibleCard);

    visibleCard.click();

    WaitUtil.getWebDriverWait(15)

            .until(ExpectedConditions.urlContains("/teams/"));

    String pageText=driver.findElement(By.tagName("body")).getText();

    String[] lines=pageText.split("\\R");

    String winningYears="";

    for(int i=0;i<lines.length;i++) {

        if(lines[i].trim().equals(teamName)) {

            for(int j=i+1;j<lines.length;j++) {

                String line=lines[j].trim();

                if(!line.isEmpty()) {

                    if(line.matches("20\\d{2}(\\s*,\\s*20\\d{2})*")) {

                        winningYears=line;

                    }

                    break;

                }

            }

            break;

        }

    }

    System.out.println(teamName+" Winning Years: "+winningYears);

    driver.navigate().back();

    WaitUtil.getWebDriverWait(15)

            .until(ExpectedConditions.numberOfElementsToBeMoreThan(teamLogos,0));

    return winningYears;

}

}
