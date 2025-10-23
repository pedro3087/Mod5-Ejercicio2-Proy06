# Steps to Complete Exercise 1 - Selenium + Cucumber Integration

## Objective
Implement a Selenium + Cucumber integration for login functionality with Scenario Outline, Background, Hooks, and Screenshots on failure.

## Project Structure
- Reuse existing `pom.xml` and add WebDriverManager dependency
- Create new structure for login module
- Implement 1 feature, 1 runner, 1 steps class, and 1 driver factory

## Steps to Execute

### 1. Update dependencies in pom.xml
- [ ] Add WebDriverManager dependency to pom.xml:
  - `io.github.bonigarcia:webdrivermanager` (version 5.6.2)
- [ ] Verify existing dependencies are compatible
- [ ] Update Java version to 17 as required

### 2. Create directory structure
- [ ] Create directory `src/test/resources/features/`
- [ ] Create directory `src/test/java/com/example/login/`
- [ ] Create subdirectories:
  - `src/test/java/com/example/login/steps/`
  - `src/test/java/com/example/login/runner/`
  - `src/test/java/com/example/login/driver/`

### 3. Create the feature file
- [ ] Create `src/test/resources/features/login.feature`
- [ ] Implement the complete feature with:
  - Background that navigates to login page
  - Scenario Outline with at least 4 combinations (valid and invalid)
  - Examples table with user, pass, and expected message columns

### 4. Implement the driver factory
- [ ] Create `src/test/java/com/example/login/driver/DriverFactory.java`
- [ ] Implement ThreadLocal WebDriver management
- [ ] Add support for Chrome, Firefox, Edge browsers
- [ ] Add headless mode support via system property
- [ ] Implement WebDriverManager integration

### 5. Implement the steps class
- [ ] Create `src/test/java/com/example/login/steps/LoginSteps.java`
- [ ] Implement steps for:
  - Given: I am on the login page
  - When: I enter username "<user>" and password "<pass>"
  - And: I press the login button
  - Then: I should see the message "<expected>"
- [ ] Use locators: #username, #password, button[type='submit'], #flash
- [ ] Add assertion with contains(expected) validation

### 6. Implement hooks
- [ ] Add @Before hook to initialize WebDriver using DriverFactory
- [ ] Add @After hook to close driver and attach screenshot on failure
- [ ] Implement screenshot capture and scenario.attach() functionality
- [ ] Add proper cleanup in @After hook

### 7. Create the Cucumber runner
- [ ] Create `src/test/java/com/example/login/runner/CucumberTest.java`
- [ ] Configure the runner with:
  - @Suite annotation
  - IncludeEngines("cucumber")
  - SelectClasspathResource("features")
  - ConfigurationParameter for glue
  - ConfigurationParameter for plugins (pretty, html, json)

### 8. Create junit-platform.properties
- [ ] Create `src/test/resources/junit-platform.properties`
- [ ] Configure pretty, html, and json plugins
- [ ] Set proper glue package configuration

### 9. Verify Maven configuration
- [ ] Ensure surefire plugin includes Cucumber tests
- [ ] Verify that reports are generated correctly
- [ ] Update surefire plugin configuration for Cucumber

### 10. Execute tests and validate
- [ ] Run `mvn clean test`
- [ ] Verify all scenarios pass
- [ ] Check reports generated in `target/cucumber-report/`
- [ ] Validate screenshot functionality on failure
- [ ] Test with different browsers (Chrome, Firefox, Edge)

### 11. Documentation and cleanup
- [ ] Verify all TODOs are implemented
- [ ] Ensure code follows best practices
- [ ] Validate HTML reports are readable
- [ ] Confirm project structure is clear

## Acceptance Criteria to Validate
- [ ] Background and Scenario Outline correctly implemented
- [ ] Data-driven testing with Examples and clear validations
- [ ] Functional hooks with screenshot on failure
- [ ] HTML report generated
- [ ] Clean code (short methods, constants for selectors)
- [ ] WebDriverManager integration working
- [ ] ThreadLocal WebDriver management
- [ ] Screenshot capture and attachment on failure
- [ ] Support for multiple browsers (Chrome, Firefox, Edge)
- [ ] Headless mode support

## Files to Create/Modify
1. `pom.xml` - Add WebDriverManager dependency and update Java version
2. `src/test/resources/features/login.feature` - Feature file
3. `src/test/java/com/example/login/driver/DriverFactory.java` - WebDriver management
4. `src/test/java/com/example/login/steps/LoginSteps.java` - Step definitions
5. `src/test/java/com/example/login/runner/CucumberTest.java` - Test runner
6. `src/test/resources/junit-platform.properties` - Cucumber configuration

## Execution Commands
- `mvn clean test` - Run all tests
- `mvn test -Dtest=CucumberTest` - Run only login tests
- `mvn test -Pchrome-headless` - Run tests in headless mode
- Open `target/cucumber-report/login.html` to view detailed report

## Test Site
- **URL**: `https://the-internet.herokuapp.com/login`
- **Valid credentials**: tomsmith / SuperSecret!
- **Invalid credentials**: Various combinations for testing
