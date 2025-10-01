package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;
import java.util.List;

public class AllOpenPositionsPage {

    public AllOpenPositionsPage(){PageFactory.initElements(Driver.getDriver(),this);}

    // Location filter elements
    @FindBy(xpath = "//span[@id='select2-filter-by-location-container']")
    public WebElement filterByLocation;

    @FindBy(xpath = "//body/section[@id='career-position-filter']/div[@class='container pb-0']/div[@class='row']/div[@id='top-filter']/div[@id='filter-menu']/form[@id='top-filter-form']/div[1]/span[1]/span[1]/span[1]")
    public WebElement filterByLocationAlt;

    @FindBy(xpath = "//li[contains(text(), 'Istanbul, Turkey')]")
    public WebElement istanbulTurkey;

    @FindBy(xpath = "//li[text()='Istanbul, Turkiye']")
    public WebElement istanbulTurkeyAlt;

    @FindBy(xpath = "//li[contains(text(), 'Istanbul')]")
    public WebElement istanbulTurkeyAlt2;

    @FindBy(xpath = "//li[contains(text(), 'Turkey')]")
    public WebElement istanbulTurkeyAlt3;

    // Department filter elements
    @FindBy(xpath = "//span[@id='select2-filter-by-department-container']")
    public WebElement filterByDepartment;

    @FindBy(xpath = "//li[contains(text(), 'Quality Assurance')]")
    public WebElement qualityAssurance;

    // Job listing elements
    @FindBy(xpath = "//div[contains(@class, 'position-list-item')]")
    public List<WebElement> jobListings;

    @FindBy(xpath = "//p[contains(@class, 'position-title')]")
    public List<WebElement> positionTitles;

    @FindBy(xpath = "//span[contains(@class, 'position-department')]")
    public List<WebElement> departments;

    @FindBy(xpath = "//div[contains(@class, 'position-location')]")
    public List<WebElement> locations;

    @FindBy(xpath = "//a[contains(text(), 'View Role')]")
    public List<WebElement> viewRoleButtons;

    @FindBy(xpath = "(//a[contains(text(), 'View Role')])[1]")
    public WebElement firstViewRoleButton;

    // Search results verification
    @FindBy(xpath = "//div[contains(@class, 'position-list-item')]")
    public WebElement jobListingContainer;

}
