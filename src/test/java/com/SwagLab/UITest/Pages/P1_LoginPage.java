package com.SwagLab.UITest.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class P1_LoginPage 
{
	// Encapsulation : Private Data + Public Method
	private WebDriver driver;

	// constructor
	public P1_LoginPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// locators
	@FindBy(id = "user-name")
	private WebElement usernameEle;

	@FindBy(id = "password")
	private WebElement passwordEle;

	@FindBy(id = "login-button")
	private WebElement loginBtn;

	// actions
	public String getAppTitle() 
	{
		return driver.getTitle();
	}

	public String getAppUrl() {
		return driver.getCurrentUrl();
	}

	public P2_InventoryPage login(String un, String psw) 
	{
		usernameEle.sendKeys(un);
		passwordEle.sendKeys(psw);
		loginBtn.click();
		return new P2_InventoryPage(driver);
	}

	/*
	 * public P1_LoginPage setUser(String un) { usernameEle.sendKeys(un); return
	 * this; }
	 * 
	 * 
	 * public P1_LoginPage setPassword(String psw) { passwordEle.sendKeys(psw);
	 * return this; }
	 * 
	 * public P2_InventoryPage ClickOnLoginButton() { loginBtn.click(); return new
	 * P2_InventoryPage(); }
	 */
}
