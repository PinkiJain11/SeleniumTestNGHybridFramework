package com.SwagLab.UITest.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.SwagLab.UITest.Base.BaseClass;

public class T1_LoginTest extends BaseClass {
	@Test(priority = 1)
	public void verifyUrl() 
	{
		String actUrl = lp.getAppUrl();
		String expUrl = "saucedemo.com";
		Assert.assertTrue(actUrl.contains(expUrl), "Url not matched");
		System.out.println("Url Matched!");

	}

	@Test(priority=2)
	public void verifyTitle()
	{
		String actTitle = lp.getAppTitle();
		String expTitle = "Swag Labs";
		Assert.assertTrue(actTitle.contains(expTitle), "Title not Matched");
		System.out.println("Title Matched!");
	}

	@Test(priority = 3)
	public void loginFeature() 
	{
		lp.login("standard_user", "secret_sauce");
		Assert.assertTrue(lp.getAppUrl().contains("inventory.html"), "Login Fail");
		System.out.println("Login Passed");
	}
}
