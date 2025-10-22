package demoproject;

import org.testng.annotations.Test;

import pages.HomePageLogoutAction;
import pages.LoginPage;

public class HomePageTest extends DemoProjectBaseClass
{
  @Test
  public void verifylogout()
  {	
	  LoginPage login=new LoginPage(driver);//loginpage(from main/java) object
	  login.enterUsernameAndPassword("carol", "1q2w3e4r");
	  login.clickOnLoginButton();
	  HomePageLogoutAction logout=new HomePageLogoutAction(driver);//homepage(from main/java) object
	  logout.accountclick();
	  logout.logoutclick();	    
  }
}
