package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ValidLoginTests extends BaseTest {

    private LoginPage loginPage;

    @BeforeTest
    public void initializeLoginPage() {
        super.setUp();
        loginPage = new LoginPage(driver, wait);
    }

    @Test(description = "Verify valid login with correct credentials")
    public void testValidLogin() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("test.user@example.com");
            loginPage.enterPassword("ValidPassword123");
            loginPage.clickLogin();
            
            wait.until(webDriver -> webDriver.getCurrentUrl().contains("lightning"));
            Assert.assertTrue(driver.getCurrentUrl().contains("lightning"), 
                    "User not redirected to lightning page after valid login");
        } catch (Exception e) {
            Assert.fail("Valid login test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login with remember me functionality")
    public void testLoginWithRememberMe() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.loginWithRememberMe("test.user@example.com", "ValidPassword123");
            
            wait.until(webDriver -> webDriver.getCurrentUrl().contains("lightning"));
            Assert.assertTrue(driver.getCurrentUrl().contains("lightning"), 
                    "User not redirected to lightning page with remember me");
        } catch (Exception e) {
            Assert.fail("Login with remember me test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify email field accepts valid email format")
    public void testValidEmailFormatAcceptance() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("valid.email+tag@salesforce.example.com");
            String enteredValue = driver.findElement(org.openqa.selenium.By.xpath("//input[@type='email']")).getAttribute("value");
            Assert.assertEquals(enteredValue, "valid.email+tag@salesforce.example.com", 
                    "Valid email format not accepted");
        } catch (Exception e) {
            Assert.fail("Email format acceptance test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify password field masks input")
    public void testPasswordFieldMasking() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterPassword("TestPassword123");
            String fieldType = driver.findElement(org.openqa.selenium.By.xpath("//input[@name='pw']")).getAttribute("type");
            Assert.assertEquals(fieldType, "password", "Password field is not masked");
        } catch (Exception e) {
            Assert.fail("Password field masking test failed: " + e.getMessage());
        }
    }

    @Test(description = "Verify login button is clickable")
    public void testLoginButtonClickable() {
        try {
            Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
            
            loginPage.enterEmail("test@salesforce.com");
            loginPage.enterPassword("Password123");
            
            boolean isClickable = driver.findElement(org.openqa.selenium.By.xpath("//input[@id='Login']")).isEnabled();
            Assert.assertTrue(isClickable, "Login button is not clickable");
        } catch (Exception e) {
            Assert.fail("Login button clickable test failed: " + e.getMessage());
        }
    }
}
