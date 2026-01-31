package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class InvalidLoginTests extends BaseTest {

    private LoginPage loginPage;

    @BeforeTest
    public void initializeLoginPage() {
        super.setUp();
        loginPage = new LoginPage(driver, wait);
    }

    @Test(description = "Verify login fails with invalid email")
    public void testLoginWithInvalidEmail() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("invalid.email@noexist.com");
            loginPage.enterPassword("ValidPassword123");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for invalid email");
        } catch (Exception e) {
            Assert.fail("Invalid email test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with incorrect password")
    public void testLoginWithIncorrectPassword() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("test.user@example.com");
            loginPage.enterPassword("WrongPassword123");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for incorrect password");
        } catch (Exception e) {
            Assert.fail("Incorrect password test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with empty email field")
    public void testLoginWithEmptyEmail() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterPassword("ValidPassword123");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for empty email");
        } catch (Exception e) {
            Assert.fail("Empty email test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with empty password field")
    public void testLoginWithEmptyPassword() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("test.user@example.com");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for empty password");
        } catch (Exception e) {
            Assert.fail("Empty password test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with both email and password empty")
    public void testLoginWithBothFieldsEmpty() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for both fields empty");
        } catch (Exception e) {
            Assert.fail("Both fields empty test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with invalid email format")
    public void testLoginWithInvalidEmailFormat() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("invalidemail");
            loginPage.enterPassword("ValidPassword123");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for invalid email format");
        } catch (Exception e) {
            Assert.fail("Invalid email format test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with special characters in password")
    public void testLoginWithSpecialCharactersInPassword() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("test.user@example.com");
            loginPage.enterPassword("!@#$%^&*()");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for special characters in password");
        } catch (Exception e) {
            Assert.fail("Special characters test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login fails with SQL injection attempt in email")
    public void testLoginWithSQLInjectionAttempt() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("' OR '1'='1");
            loginPage.enterPassword("' OR '1'='1");
            loginPage.clickLogin();
            
            wait.until(webDriver -> loginPage.isErrorMessageDisplayed());
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                    "Error message not displayed for SQL injection attempt");
        } catch (Exception e) {
            Assert.fail("SQL injection test failed: " + e.getMessage());
        }
    }
}
