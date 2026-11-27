package pages;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import utils.WaitUtil;

public class PointsTablePage {

    private WebDriver driver;

    // Locators

    private By pointsTables=By.cssSelector(

            "table[data-testid^='ipl-points-table-']"

    );

    public PointsTablePage(WebDriver driver) {

        this.driver=driver;

    }

    // Get currently visible points table

    public WebElement getVisiblePointsTable() {

        List<WebElement> tables=driver.findElements(pointsTables);

        for(WebElement table:tables) {

            if(table.isDisplayed()) {

                return table;

            }

        }

        throw new RuntimeException("Visible Points Table not found");

    }

    public void openPointsTable() {

        driver.get("https://www.iplt20.com/points-table");

        WaitUtil.getWebDriverWait(20).until(driver -> {

            List<WebElement> tables=driver.findElements(pointsTables);

            for(WebElement table:tables) {

                if(table.isDisplayed()) {

                    return true;

                }

            }

            return false;

        });

        WaitUtil.getWebDriverWait(15).until(driver -> {

            WebElement table=getVisiblePointsTable();

            return table.findElements(By.cssSelector("tbody tr")).size()>0;

        });

    }

    public int getTop1Rank() {

        WebElement table=getVisiblePointsTable();

        WebElement firstRow=table.findElement(

                By.cssSelector("tbody tr:first-child")

        );

        String str=firstRow.findElement(

                By.cssSelector("td:first-child")

        ).getText();

        return Integer.parseInt(str.trim());

    }

    public String getTop1Team() {

        WebElement table=getVisiblePointsTable();

        WebElement firstRow=table.findElement(

                By.cssSelector("tbody tr:first-child")

        );

        // Get full team name from aria-label

        List<WebElement> teamLinks=firstRow.findElements(

                By.cssSelector("a[aria-label]")

        );

        if(!teamLinks.isEmpty()) {

            return teamLinks.get(0).getAttribute("aria-label");

        }

        // Get team name or short code from team column

        List<WebElement> teamNames=firstRow.findElements(

                By.cssSelector("[data-testid='ipl-points-table-team']")

        );

        if(!teamNames.isEmpty()) {

            String teamCode=teamNames.get(0).getText().trim();

            switch(teamCode) {

                case "RCB":

                    return "Royal Challengers Bengaluru";

                case "CSK":

                    return "Chennai Super Kings";

                case "MI":

                    return "Mumbai Indians";

                case "KKR":

                    return "Kolkata Knight Riders";

                case "SRH":

                    return "Sunrisers Hyderabad";

                case "DC":

                    return "Delhi Capitals";

                case "PBKS":

                    return "Punjab Kings";

                case "RR":

                    return "Rajasthan Royals";

                case "GT":

                    return "Gujarat Titans";

                case "LSG":

                    return "Lucknow Super Giants";

                default:

                    return teamCode;

            }

        }

        throw new RuntimeException("Rank 1 team name not found");

    }

    public int getTop1PlayedMatches() {

        WebElement table=getVisiblePointsTable();

        WebElement firstRow=table.findElement(

                By.cssSelector("tbody tr:first-child")

        );

        List<WebElement> cells=firstRow.findElements(By.tagName("td"));

        return Integer.parseInt(cells.get(1).getText().trim());

    }

    public int getTop1Points() {

        WebElement table=getVisiblePointsTable();

        WebElement firstRow=table.findElement(

                By.cssSelector("tbody tr:first-child")

        );

        List<WebElement> cells=firstRow.findElements(By.tagName("td"));

        return Integer.parseInt(cells.get(4).getText().trim());

    }

}