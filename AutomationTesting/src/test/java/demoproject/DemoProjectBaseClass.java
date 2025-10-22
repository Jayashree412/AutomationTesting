package demoproject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class DemoProjectBaseClass 
{
	public WebDriver driver;//this driver goes to Loginpage class in main/java
  
  @BeforeMethod
  public void beforeMethod() 
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.qabible.in/payrollapp/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));//Duration is a class. It's applied only in BaseClass
	  //We provide Implicit wait . Here for all elements the wait is applied
  }

  @AfterMethod
  public void afterMethod() 
  {
	  
  }

}
