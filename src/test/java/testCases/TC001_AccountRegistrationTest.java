package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrstionPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	
	

	@Test(groups= {"sanity", "master"})
	public void Verify_account_registration() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		Thread.sleep(3000);
		
		AccountRegistrstionPage regpage = new AccountRegistrstionPage(driver);
		
		regpage.setFirstName(randomString());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTel(randomNumber());
		
		String password = randomPass();
		regpage.setPass(password);
		regpage.setConfPass(password);
		
		regpage.clickCheckPolicy();
		regpage.clickContinue();
		
		String confirmMsg =regpage.getConfirmationMsg();
		
		Assert.assertEquals(confirmMsg, "Your Account Has Been Created!");
		
	}
	
	
	
}
