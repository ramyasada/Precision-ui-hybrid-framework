
package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FooterPage {

    private WebDriver driver;

    // Locators
    private By teamLinks=By.xpath("//a[contains(normalize-space(.),'Chennai Super Kings') or contains(normalize-space(.),'Delhi Capitals') or contains(normalize-space(.),'Gujarat Titans') or contains(normalize-space(.),'Kolkata Knight Riders') or contains(normalize-space(.),'Lucknow Super Giants') or contains(normalize-space(.),'Mumbai Indians') or contains(normalize-space(.),'Punjab Kings') or contains(normalize-space(.),'Rajasthan Royals') or contains(normalize-space(.),'Royal Challengers') or contains(normalize-space(.),'Sunrisers Hyderabad')]");

    private By aboutLinks=By.xpath("//a[normalize-space()='Anti Corruption' or normalize-space()='Anti Doping' or normalize-space()='Anti Discrimination' or contains(normalize-space(.),'Suspected Illegal Action')]");

    private By guidelinesLinks=By.xpath("//a[contains(normalize-space(.),'Match Playing Conditions') or contains(normalize-space(.),'PMOA Minimum Standard') or contains(normalize-space(.),'Code of Conduct') or contains(normalize-space(.),'Regulations') or contains(normalize-space(.),'Media Accreditation') or contains(normalize-space(.),'Ticket Terms') or contains(normalize-space(.),'Image Use Terms')]");

    private By contactLinks=By.xpath("//*[normalize-space()='Contact Us']");
    
    public FooterPage(WebDriver driver) {
        this.driver=driver;
    }

    public void scrollToBottom() {
        JavascriptExecutor jse=(JavascriptExecutor)driver;
        jse.executeScript("window.scrollTo(0,document.body.scrollHeight)");
    }

    public List<WebElement> getFooterLinks(String sectionName) {

        By locator=null;

        if(sectionName.equals("TEAM")) {
            locator=teamLinks;
        }
        else if(sectionName.equals("ABOUT")) {
            locator=aboutLinks;
        }
        else if(sectionName.equals("GUIDELINES")) {
            locator=guidelinesLinks;
        }
        else if(sectionName.equals("CONTACT")) {
            locator=contactLinks;
        }

        if(locator==null) {
            throw new IllegalArgumentException("Invalid footer section: "+sectionName);
        }

        return driver.findElements(locator);
    }

    public boolean isSectionDisplayed(String sectionName) {
        return getFooterLinks(sectionName).size()>0;
    }
}
