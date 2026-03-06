package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistraionTest extends BaseClass {
	
	
	
	@Test(groups={"regression","master"})
	public void verify_account_registration()
	{
		
		logger.info("**** Starting TC001_AccountRegistraionTest ****");
		try 
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on clickMyAccount Link");
		
		hp.clickRegister();
		logger.info("Clicked on clickRegister Link");
		
		
		AccountRegistrationPage regPage=new AccountRegistrationPage(driver);
		
		logger.info("Providind customer detail");
		regPage.setFirstName(randomeString().toUpperCase());
		regPage.setLastName(randomeString().toUpperCase());
		regPage.setEmail(randomeString()+"@gmail.com");
		regPage.setTelephone(randomeNumber());
		
		String password=randomeAlphaNumeric();
		
		regPage.setPassword(password);
		regPage.setConfirmPassword(password);
		
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		
		String confmsg=regPage.getConfirmationMsg();
		
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
	
	catch(Exception e)
	{
		logger.error("Test failed");
		logger.debug("Debug log");
		Assert.fail();
	}
	
		logger.info("Finished TC001_AccountRegistraionTest ");
	}
	}
