package sampletestng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class AssignmentOct16 
{
  @Test(priority = 1)
  public void method1() 
  {
	  System.out.println("Method One");
  }
  @Test(priority = 2)
  public void method2()
  {
	  System.out.println("Method Two");
  }
  @BeforeMethod
  public void beforeMethod() 
  {
	  System.out.println("Before Method");
  }

  @AfterMethod
  public void afterMethod() 
  {
	  System.out.println("After Method");
  }

  @BeforeClass
  public void beforeClass() 
  {
	  System.out.println("Before Class");
  }

  @AfterClass
  public void afterClass() 
  {
	  System.out.println("After Class");
  }

}
