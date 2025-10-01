package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;
import java.util.List;

public class CareersPage {

    public CareersPage(){PageFactory.initElements(Driver.getDriver(),this);}

    @FindBy(xpath = "//h1[contains(text(), 'Careers')]")
    public WebElement careersHeading;

    // Alternative selectors for careers heading
    @FindBy(xpath = "//h1[contains(text(), 'careers')]")
    public WebElement careersHeadingAlt;

    @FindBy(xpath = "//h2[contains(text(), 'Careers')]")
    public WebElement careersHeadingAlt2;

    // Page body for general verification
    @FindBy(xpath = "//body")
    public WebElement pageBody;

    // Locations section elements
    @FindBy(xpath = "//h2[contains(text(), 'Locations')]")
    public WebElement locationsSection;

    @FindBy(xpath = "//img[@alt='New York']")
    public WebElement newYorkLocation;

    @FindBy(xpath = "//i[@class='icon-arrow-right location-slider-next ml-4 text-xsmall text-dark']")
    public WebElement locationSliderNext;

    @FindBy(xpath = "//img[@alt='Helsinki']")
    public WebElement helsinkiLocation;

    @FindBy(xpath = "//img[@alt='Istanbul']")
    public WebElement istanbulLocation;

    @FindBy(xpath = "//div[contains(@class, 'location-slider')]")
    public WebElement locationSlider;

    // Teams section elements
    @FindBy(xpath = "//h2[contains(text(), 'Teams')]")
    public WebElement teamsSection;

    @FindBy(xpath = "//h3[normalize-space()='Customer Success']")
    public WebElement customerSuccessTeam;

    @FindBy(xpath = "//h3[normalize-space()='Sales']")
    public WebElement salesTeam;

    @FindBy(xpath = "//h3[normalize-space()='Product & Engineering']")
    public WebElement productEngineeringTeam;

    @FindBy(xpath = "//h3[normalize-space()='Quality Assurance']")
    public WebElement qualityAssuranceTeam;

    // Life at Insider section
    @FindBy(xpath = "//h2[normalize-space()='Life at Insider']")
    public WebElement lifeAtInsiderSection;

    @FindBy(xpath = "//div[contains(@class, 'life-at-insider')]")
    public WebElement lifeAtInsiderContent;

    // All team elements for verification
    @FindBy(xpath = "//h3[contains(@class, 'team-title')]")
    public List<WebElement> allTeams;

    // All location elements for verification
    @FindBy(xpath = "//img[contains(@alt, '')]")
    public List<WebElement> allLocationImages;

    // Page sections for verification
    @FindBy(xpath = "//section[contains(@class, 'locations')]")
    public WebElement locationsBlock;

    @FindBy(xpath = "//section[contains(@class, 'teams')]")
    public WebElement teamsBlock;

    @FindBy(xpath = "//section[contains(@class, 'life-at-insider')]")
    public WebElement lifeAtInsiderBlock;
}
