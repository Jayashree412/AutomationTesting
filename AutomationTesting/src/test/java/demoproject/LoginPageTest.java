package demoproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.LoginPage;//importing the LoginPage from main/java

public class LoginPageTest extends DemoProjectBaseClass
{
  @Test
  @Parameters({"userName","password"})
  public void verifyValidCredentials(String userName,String password) 
  {
	  LoginPage mainjavaclass=new LoginPage(driver);//Baseclass(DemoProjectBaseClass) driver is passed here
	  mainjavaclass.enterUsernameAndPassword(userName,password);
	  mainjavaclass.clickOnLoginButton();	  
  }
  @Test
  public void verifyInvalidUsername() 
  {
	  LoginPage mainjavaclass=new LoginPage(driver);//Baseclass(DemoProjectBaseClass) driver is passed here
	  mainjavaclass.enterUsernameAndPassword("cl", "1q2w3e4r");
	  mainjavaclass.clickOnLoginButton();	  
  }
  @Test
  public void verifyInvalidPassword() 
  {
	  LoginPage mainjavaclass=new LoginPage(driver);//Baseclass(DemoProjectBaseClass) driver is passed here
	  mainjavaclass.enterUsernameAndPassword("carol", "1q2w");
	  mainjavaclass.clickOnLoginButton();	  
  }
  @Test(dataProvider = "credentials")
  public void verifyInvalidCredentials(String userName,String password) 
  {
	  LoginPage mainjavaclass=new LoginPage(driver);//Baseclass(DemoProjectBaseClass) driver is passed here
	  mainjavaclass.enterUsernameAndPassword(userName,password);
	  mainjavaclass.clickOnLoginButton();	  
  }
  @DataProvider(name="credentials")
  public Object testData()
  {
	  Object data[][]={{"cl","carol"},{"1q2w3e4r","1q2w"}};
	  return data;
  }
  
  
}
//POM-Page Object Model with Page Factory-Design pattern--main advantage is code reuseability
//for each page we create separate classes so to avoid that POM is used(login page, logout classes)
//code created in main can be resued in test 
//First step--all webpages has 2 classes which are page class and test class
//Page class-SRC Main java--code
//Test class-SRC test java--for test cases(assertions,chaining of pages and chaining of methods)
//In main/java we use normal class
//In test/java we use TestNG class
//We first create a class in main/java with code like finding elements and such later we create a class in test/java and create a object by extending base class
//Parameterization is of 2 types-dataprovider(this is provided by Array set),parameter(Through XML -which helps for cross browser testing)
