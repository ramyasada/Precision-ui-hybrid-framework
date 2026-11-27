package pages;

import org.openqa.selenium.WebDriver;

import utils.ConfigReader;
import utils.WaitUtil;

public class NewsPage {

    private WebDriver driver;

    // Constructor
    public NewsPage(WebDriver driver) {
        this.driver=driver;
    }
    public void openAuction2026Article() {

        driver.get(ConfigReader.getProperty("auctionArticleUrl"));

        String title=ConfigReader.getProperty("auctionArticleTitle");

        WaitUtil.getWebDriverWait(20).until(
                driver -> driver.getPageSource().contains(title)
        );
    }

    public boolean isAuction2026ArticleDisplayed() {

        String pageContent=driver.getPageSource();

        String title=ConfigReader.getProperty("auctionArticleTitle");

        return pageContent.contains(title)
                && pageContent.contains("2026");
    }
}