package testCases;




import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;




public class TC002_LoginTest extends BaseClass {

	@Test(groups={"sanity","master"})
	public void verify_login() throws InterruptedException
	{
		logger.info("****Starting TC_002_LoginTest****");
		
		
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		Thread.sleep(2000);

		//Assert.assertTrue(driver.getPageSource().contains("Warning"),
		                  //"Expected warning message not displayed");
		
		/*
		 //MyAccount MyAccountPage 
		MyAccountPage map=new MyAccountPage(driver);
		boolean targetpage=map.isMyccountPageExist();
		//Assert.assertEquals(targetpage,true,"login failed");
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
		    e.printStackTrace();
		    Assert.fail(e.getMessage());
		} 
		*/
	
		logger.info("****finish TC_002_LoginTest****");
	}
	
}
