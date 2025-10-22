package sampletestng;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class JavaScriptExecutor 
{
	public WebDriver driver;
  @Test
  public void javaScriptExample() 
  {
	  JavascriptExecutor executor= (JavascriptExecutor) driver;//initializing the java script
	  executor.executeScript("window.scrollBy(0,1000)");//executeScript is an abstract method inside the JavascriptExecutor. ScrollBy is a method inside this.
	  executor.executeScript("window.scrollBy(0,-1000)");
	  WebElement searchitem=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	  searchitem.click();//when the normal click is not working we can use the Javascript executor click
	  //executor.executeScript("arguments[0].click();",searchitem );//executeScript is an abstract method
  }
  @BeforeMethod
  public void beforeMethod() 
  {
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() 
  {
	  
  }
}
//Java script executer-It is an interface. To use Scroll up and scroll down. ExecuteScript is the only method inside this Java script executor
//execute script method- we use this class to scroll up, click to avoid interactions error
//WebDriver can't use this executeScript
//ScriptKey????
//executor--scroll,click,
//Send keys and click