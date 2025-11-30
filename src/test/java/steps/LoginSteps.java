package steps;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utills.ExtentManager;
import com.aventstack.extentreports.MediaEntityBuilder;


public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver = BaseTest.getDriver();
        loginPage = new LoginPage(driver);
       // ExtentManager.info("User is on login page");
        ExtentManager.passWithScreenshot(driver, "url is launched ", "user is able to launch");
        // test.pass("Login successful", MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot("testValidLogin")).build());      } else {


    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        ExtentManager.passWithScreenshot(driver, "enter username ", "user is able to launch");

        // ExtentManager.info("Entered username: " + username);
        loginPage.enterPassword(password);
        ExtentManager.passWithScreenshot(driver, "enter password ", "user is able to launch");
        //ExtentManager.info("Entered password");
    }

    @And("clicks login")
    public void clicks_login() {
        loginPage.clickLogin();
       // ExtentManager.info("Clicked login button");
    }

    @Then("user should see welcome banner")
    public void user_should_see_welcome_banner() {
        try {
            boolean visible = loginPage.isWelcomeVisible();

            if (visible) {
                ExtentManager.passWithScreenshot(driver, "Login successful", "testValidLogin");
            } else {
                ExtentManager.failWithScreenshot(driver, "Login failed", "testValidLogin");
                throw new AssertionError("Welcome banner not visible");
            }
        } catch (Exception e) {
            // ✅ Log exception to ExtentReport
            ExtentManager.failWithScreenshot(driver, "Exception occurred: " + e.getMessage(), "testValidLogin");
            throw e; // rethrow so Cucumber marks scenario as failed
        }
    }

    @Then("user should not see welcome banner")
    public void user_should_not_see_welcome_banner() {
        boolean visible = loginPage.isWelcomeVisible();
       // String screenshotPath = takeScreenshot(driver, "testInvalidLogin");

        if (!visible) {
            ExtentManager.passWithScreenshot(driver, "Login failed as expected", "testInvalidLogin");
        } else {
            ExtentManager.failWithScreenshot(driver, "Unexpected login success", "testInvalidLogin");
            throw new AssertionError("Unexpected welcome banner visible");
        }

    }
}