package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class QualityAssurancePage {

    public QualityAssurancePage(){PageFactory.initElements(Driver.getDriver(),this);}

    // Page verification elements
    @FindBy(xpath = "//title[contains(text(), 'Quality Assurance')]")
    public WebElement pageTitle;

    @FindBy(xpath = "//h1[contains(text(), 'Quality Assurance')]")
    public WebElement qaHeading;

    // Main action button
    @FindBy(xpath = "//a[contains(text(), 'See all QA jobs')]")
    public WebElement seeAllQaJobsButton;

    // Alternative selectors for the button
    @FindBy(xpath = "//a[text()='See all QA jobs']")
    public WebElement seeAllQaJobs;

    @FindBy(xpath = "//button[contains(text(), 'See all QA jobs')]")
    public WebElement seeAllQaJobsButtonAlt;

    // Page content verification
    @FindBy(xpath = "//div[contains(@class, 'qa-jobs')]")
    public WebElement qaJobsSection;

    @FindBy(xpath = "//p[contains(text(), 'Quality Assurance')]")
    public WebElement qaDescription;

    // Navigation elements
    @FindBy(xpath = "//nav[contains(@class, 'breadcrumb')]")
    public WebElement breadcrumb;

    // Page body for general verification
    @FindBy(xpath = "//body")
    public WebElement pageBody;
}
