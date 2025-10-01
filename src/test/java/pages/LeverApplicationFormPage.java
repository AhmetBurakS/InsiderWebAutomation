package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class LeverApplicationFormPage {

    public LeverApplicationFormPage(){PageFactory.initElements(Driver.getDriver(),this);}

    // Page verification elements
    @FindBy(xpath = "//title[contains(text(), 'Lever')]")
    public WebElement pageTitle;

    @FindBy(xpath = "//body[contains(@class, 'lever')]")
    public WebElement leverPageBody;

    // Application form elements
    @FindBy(xpath = "//a[contains(text(), 'Apply for this job')]")
    public WebElement applyButton;

    @FindBy(xpath = "//button[contains(text(), 'Apply for this job')]")
    public WebElement applyButtonAlt;

    // Form fields
    @FindBy(xpath = "//input[@name='name']")
    public WebElement nameField;

    @FindBy(xpath = "//input[@name='email']")
    public WebElement emailField;

    @FindBy(xpath = "//input[@name='phone']")
    public WebElement phoneField;

    @FindBy(xpath = "//textarea[@name='comments']")
    public WebElement commentsField;

    // File upload
    @FindBy(xpath = "//input[@type='file']")
    public WebElement resumeUpload;

    // Submit button
    @FindBy(xpath = "//button[@type='submit']")
    public WebElement submitButton;

    // Page verification
    @FindBy(xpath = "//div[contains(@class, 'application-form')]")
    public WebElement applicationForm;

    @FindBy(xpath = "//h1[contains(text(), 'Apply')]")
    public WebElement applicationHeading;

    // Lever specific elements
    @FindBy(xpath = "//div[contains(@class, 'lever-form')]")
    public WebElement leverForm;

    @FindBy(xpath = "//img[contains(@alt, 'Lever')]")
    public WebElement leverLogo;
}
