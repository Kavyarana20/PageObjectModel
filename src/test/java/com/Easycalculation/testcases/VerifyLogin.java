package com.Easycalculation.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Easycalculation.page.LoginEasyCal;

import Library.Reusability;
import Utility.Helper;

public class VerifyLogin {
	public WebDriver driver;
	@Test
	public void CheckValidUser()
	{
		WebDriver driver = Helper. startBrowser("Chrome", "https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedSceenShot(driver, "Step1. Login to Easycalculation Application");
		LoginEasyCal loginPageEasyCal= PageFactory.initElements(driver, LoginEasyCal.class);
		loginPageEasyCal.login_EasyCal("9740673180" , "raghubn@123");
		
		Reusability.capturedSceenShot(driver, "Step2. Logout of the Application");
		
	}
	

}
