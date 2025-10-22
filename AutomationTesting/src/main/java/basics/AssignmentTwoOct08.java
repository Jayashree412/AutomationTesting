package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AssignmentTwoOct08 extends BaseClass
{

	public static void main(String[] args) 
	{
		AssignmentTwoOct08 obj=new AssignmentTwoOct08();
		obj.browserIntialization();
		obj.hello();

	}
	public void hello()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		List<WebElement> message=driver.findElements(By.className("form-control"));
		for(WebElement msg:message)
		{
			msg.sendKeys("Hello Selenium");
		}

	}

}
