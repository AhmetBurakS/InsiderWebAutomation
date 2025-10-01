# Insider Web Automation Test Framework

This project contains automated test scenarios for the Insider website (https://useinsider.com/) using Java, Selenium WebDriver, and TestNG framework following Page Object Model (POM) design pattern.

## Test Scenarios

The framework includes 5 comprehensive test scenarios:

### Test Case 1: Home Page Verification
- **Objective**: Visit https://useinsider.com/ and verify the Insider home page is opened
- **Verifications**:
  - Page title contains "Insider"
  - Page URL contains "useinsider.com"
  - Navigation bar is displayed
  - Company dropdown menu is present

### Test Case 2: Careers Page Navigation and Sections
- **Objective**: Navigate to Careers page and verify all required sections
- **Steps**:
  - Hover over "Company" menu in navigation bar
  - Select "Careers" option
- **Verifications**:
  - Careers page is loaded
  - Locations section is displayed
  - Teams section is displayed (Customer Success, Sales, Product & Engineering)
  - Life at Insider section is displayed

### Test Case 3: QA Jobs Filtering
- **Objective**: Filter QA jobs by location and department
- **Steps**:
  - Navigate to https://useinsider.com/careers/quality-assurance/
  - Click "See all QA jobs" button
  - Filter by Location: "Istanbul, Turkey"
  - Filter by Department: "Quality Assurance"
- **Verifications**:
  - Jobs list is present and filtered correctly

### Test Case 4: Job Details Verification
- **Objective**: Verify all filtered jobs contain correct information
- **Verifications**:
  - All job positions contain "Quality Assurance"
  - All departments contain "Quality Assurance"
  - All locations contain "Istanbul, Turkey"

### Test Case 5: Application Form Redirection
- **Objective**: Verify "View Role" button redirects to Lever application form
- **Steps**:
  - Click "View Role" button on any job listing
- **Verifications**:
  - Redirects to Lever application form page
  - Application form elements are present

## Framework Structure

```
src/test/java/
├── pages/                          # Page Object Model classes
│   ├── HomePage.java              # Home page elements and methods
│   ├── CareersPage.java           # Careers page elements and methods
│   ├── QualityAssurancePage.java  # QA page elements and methods
│   ├── AllOpenPositionsPage.java  # Job listings page elements and methods
│   └── LeverApplicationFormPage.java # Lever form page elements and methods
├── tests/                         # Test classes
│   └── InsiderE2ETest.java       # Main test class with all scenarios
├── utilities/                     # Utility classes
│   ├── Driver.java               # WebDriver setup and management
│   ├── ReusableMethods.java      # Common utility methods
│   └── ConfigReader.java         # Configuration file reader
└── runner/                       # Test execution
    └── TestRunner.java           # TestNG runner class
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser (latest version)
- ChromeDriver (automatically managed by Selenium)

## Dependencies

The project uses the following main dependencies:

- **Selenium WebDriver 4.29.0**: Web automation framework
- **TestNG 7.10.2**: Testing framework
- **JUnit Jupiter 5.12.1**: Additional testing utilities
- **Allure TestNG 2.29.0**: Test reporting

## Configuration

### Browser Configuration
Edit `configuration.properties` to set browser preferences:
```properties
browser=chrome
BaseURL=https://useinsider.com/
URL=https://useinsider.com/careers/quality-assurance/
```

### Supported Browsers
- Chrome (default)
- Firefox
- Safari
- Edge

## Running Tests

### Using Maven
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=InsiderE2ETest

# Run with specific browser
mvn test -Dbrowser=firefox
```

### Using TestNG XML
```bash
# Run using TestNG XML configuration
mvn test -DsuiteXmlFile=testNG.xml
```

### Using IDE
1. Right-click on `InsiderE2ETest.java`
2. Select "Run 'InsiderE2ETest'"
3. Or run individual test methods

## Page Object Model (POM) Implementation

The framework follows POM design pattern with the following principles:

- **Separation of Concerns**: Each page has its own class with elements and methods
- **Reusability**: Common methods are in `ReusableMethods` utility class
- **Maintainability**: Centralized element locators using `@FindBy` annotations
- **Optimized Selectors**: Uses both XPath and CSS selectors for better reliability

## Key Features

### Optimized Element Selectors
- Uses `@FindBy` annotations with optimized XPath and CSS selectors
- Multiple selector strategies for better reliability
- Dynamic element handling for lists and collections

### Robust Assertions
- Custom assertion methods in `ReusableMethods`
- Detailed error messages for better debugging
- Multiple verification strategies for each element

### Error Handling
- Try-catch blocks for element interactions
- Fallback mechanisms (e.g., JavaScript clicks)
- Comprehensive exception handling

### Wait Strategies
- Implicit waits (15 seconds)
- Explicit waits for specific conditions
- Custom wait methods for different scenarios

## Test Reports

Test results are generated in:
- `target/surefire-reports/`: Surefire test reports
- `target/allure-results/`: Allure test results (if Allure is configured)

## Best Practices Implemented

1. **Clean Code**: Readable and maintainable code structure
2. **DRY Principle**: Reusable methods and utilities
3. **Single Responsibility**: Each class has a specific purpose
4. **Proper Naming**: Descriptive method and variable names
5. **Documentation**: Comprehensive comments and documentation
6. **Configuration Management**: Externalized configuration
7. **Cross-browser Support**: Multiple browser support
8. **Parallel Execution**: TestNG parallel execution support

## Troubleshooting

### Common Issues

1. **ChromeDriver Issues**: Ensure Chrome browser is updated to latest version
2. **Element Not Found**: Check if selectors need updating due to website changes
3. **Timeout Issues**: Increase wait times in `ReusableMethods` if needed
4. **Browser Compatibility**: Test on different browsers if issues occur



## Future Enhancements

- Add data-driven testing capabilities
- Implement API testing integration
- Add visual regression testing
- Enhance reporting with screenshots
- Add mobile testing support
- Implement CI/CD pipeline integration


