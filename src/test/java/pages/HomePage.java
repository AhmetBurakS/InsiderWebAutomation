package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class HomePage {

    public HomePage(){PageFactory.initElements(Driver.getDriver(),this);}

    // Main navigation elements
    @FindBy(xpath = "//a[@class='nav-link account text-center text-lg-left']")
    public WebElement loginButton;

    // Company dropdown menu - multiple selectors for better reliability
    @FindBy(xpath = "//a[normalize-space(text())='Company']")
    public WebElement companyDropdownMenu;

    @FindBy(xpath = "//a[contains(text(), 'Company')]")
    public WebElement companyDropdownMenuAlt;

    @FindBy(xpath = "//li[contains(@class, 'nav-item')]//a[contains(text(), 'Company')]")
    public WebElement companyDropdownMenuAlt2;

    // Careers link - multiple selectors
    @FindBy(xpath = "//a[normalize-space()='Careers']")
    public WebElement careers;

    @FindBy(xpath = "//a[contains(text(), 'Careers')]")
    public WebElement careersAlt;

    @FindBy(xpath = "//a[contains(@href, 'careers')]")
    public WebElement careersAlt2;

    // Page verification elements
    @FindBy(xpath = "//title[contains(text(), 'Insider')]")
    public WebElement pageTitle;

    @FindBy(xpath = "//img[@alt='Insider']")
    public WebElement insiderLogo;

    @FindBy(xpath = "//h1[contains(text(), 'Insider')]")
    public WebElement mainHeading;

    // Company dropdown menu items
    @FindBy(xpath = "//div[contains(@class, 'dropdown-menu')]//a[contains(text(), 'Careers')]")
    public WebElement careersDropdownItem;

    // Page load verification
    @FindBy(xpath = "//body")
    public WebElement pageBody;

    // Navigation menu
    @FindBy(xpath = "//nav[contains(@class, 'navbar')]")
    public WebElement navigationBar;
}
