package sampletestng;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class TestAnnotations {
  @Test
  public void display() 
  {
	  System.out.println("Display Method");
  }
  @Test
  public void method1()
  {
	  System.out.println("Method One");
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

}
//Before method--execute before the method(display)
//after method-execute after the method(display)
//For real time example before method we can provide the page load to provide the login and after method we can provide quit
//for multiple methods, the before and after methods  run for each method execution
//Before method,before class, after method, after class--assignment