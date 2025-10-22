package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AssignmentOneOct08 extends BaseClass
{

	public static void main(String[] args) 
	{
		AssignmentOneOct08 assignmentone=new AssignmentOneOct08();
		assignmentone.browserIntialization();
		assignmentone.getTotal();

	}
	public void getTotal()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement valueA=driver.findElement(By.id("value-a"));
		valueA.sendKeys("10");
		WebElement valueB=driver.findElement(By.id("value-b"));
		valueB.sendKeys("20");
		WebElement gettotal=driver.findElement(By.id("button-two"));
		gettotal.click();
		//driver.quit();
		
	}

}
