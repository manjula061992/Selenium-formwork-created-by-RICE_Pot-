package com.salesforce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@name='pw']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) throws Exception {
        try {
            emailField.clear();
            emailField.sendKeys(email);
        } catch (Exception e) {
            throw new Exception("Failed to enter email: " + e.getMessage());
        }
    }

    public void enterPassword(String password) throws Exception {
        try {
            passwordField.clear();
            passwordField.sendKeys(password);
        } catch (Exception e) {
            throw new Exception("Failed to enter password: " + e.getMessage());
        }
    }

    public void clickRememberMe() throws Exception {
        try {
            if (!rememberMeCheckbox.isSelected()) {
                rememberMeCheckbox.click();
            }
        } catch (Exception e) {
            throw new Exception("Failed to click remember me: " + e.getMessage());
        }
    }

    public void clickLogin() throws Exception {
        try {
            loginButton.click();
        } catch (Exception e) {
            throw new Exception("Failed to click login button: " + e.getMessage());
        }
    }

    public void login(String email, String password) throws Exception {
        try {
            enterEmail(email);
            enterPassword(password);
            clickLogin();
        } catch (Exception e) {
            throw new Exception("Login process failed: " + e.getMessage());
        }
    }

    public void loginWithRememberMe(String email, String password) throws Exception {
        try {
            enterEmail(email);
            enterPassword(password);
            clickRememberMe();
            clickLogin();
        } catch (Exception e) {
            throw new Exception("Login with remember me failed: " + e.getMessage());
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() throws Exception {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            throw new Exception("Failed to get error message: " + e.getMessage());
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            return emailField.isDisplayed() && passwordField.isDisplayed() && loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
