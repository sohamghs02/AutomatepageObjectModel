package com.ibm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	@FindBy (how = How.ID, using = "username")
	private WebElement userNameInput;
	@FindBy (how = How.ID, using = "password")
    private WebElement passwordInput;
	@FindBy (how = How.ID, using = "submit")
    private WebElement submitButton;
	@FindBy (how = How.ID, using = "error")
    private WebElement errorMessage;

    WebDriver driver;

    public loginPage(WebDriver driver) {
        this.driver = driver;
        driver.get("https://practicetestautomation.com/practice-test-login/");

//        setUserNameInput(By.id("username"));
//        setPasswordInput(By.id("password"));
//        setSubmitButton(By.id("submit"));
//        setErrorMessage(By.id("error")); 
        PageFactory.initElements(driver, this);
    }
    
 // Getters & Setters
//    public By getUserNameInput() {
//        return userNameInput;
//    }
//
//    public void setUserNameInput(By userNameInput) {
//        this.userNameInput = userNameInput;
//    }
//
//    public By getPasswordInput() {
//        return passwordInput;
//    }
//
//    public void setPasswordInput(By passwordInput) {
//        this.passwordInput = passwordInput;
//    }
//
//    public By getSubmitButton() {
//        return submitButton;
//    }
//
//    public void setSubmitButton(By submitButton) {
//        this.submitButton = submitButton;
//    }
//    
//	public By getErrorMessage() {
//	    return errorMessage;
//	}
//	public void setErrorMessage(By errorMessage) {
//		this.errorMessage = errorMessage;
//	}


    // Actions
    public void enterUsername(String username) {
        userNameInput.clear();
        userNameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickSubmit() {
        submitButton.click();
    }
    

    // Login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSubmit();
    }    

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    public String getCurrentPageTitle() {
    		return driver.getTitle();
    }
    
    public boolean isErrorMessageDisplayed() {
    		return errorMessage.isDisplayed();
    }
}