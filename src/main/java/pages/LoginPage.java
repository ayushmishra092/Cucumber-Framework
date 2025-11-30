package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    // 🔹 Constructor initializes elements
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // 🔹 Locators using @FindBy
    @FindBy(xpath = "//input[@id='inputUsername']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@name='inputPassword']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[text()='Sign In']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@id='welcome']")
    private WebElement welcomeBanner;

    // 🔹 Page Actions
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    // 🔹 Validations
    public boolean isWelcomeVisible() {
        return welcomeBanner.isDisplayed();
    }

    public String getWelcomeText() {
        return welcomeBanner.getText();
    }
}