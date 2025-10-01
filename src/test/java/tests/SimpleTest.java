package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class SimpleTest {

    HomePage homePage;

    @BeforeMethod
    public void setUp() {
        Driver.getDriver().get(ConfigReader.getProperty("BaseURL"));
        homePage = new HomePage();
    }

    @Test(description = "Simple test to verify basic setup")
    public void testBasicSetup() {
        System.out.println("Starting basic setup test...");
        
        // Print page info
        ReusableMethods.printPageInfo();
        
        // Take screenshot
        ReusableMethods.takeScreenshot("basic_setup");
        
        // Verify page loaded
        ReusableMethods.assertPageTitle("Insider");
        ReusableMethods.assertPageURL("useinsider.com");
        
        System.out.println("✓ Basic setup test PASSED");
    }

    @AfterMethod
    public void tearDown() {
        Driver.closeDriver();
    }
}

