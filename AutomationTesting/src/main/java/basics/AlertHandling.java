package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AlertHandling extends BaseClass
{

	public static void main(String[] args) 
	{
		AlertHandling alert=new AlertHandling();
		alert.browserIntialization();
		alert.alerts();
		alert.clickCancel();
		alert.alertInput();

	}
	public void alerts()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement box=driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		box.click();
		driver.switchTo().alert().accept();
	}
	public void clickCancel()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement checkBox=driver.findElement(By.xpath("//button[@class='btn btn-warning']"));
		checkBox.click();
		driver.switchTo().alert().dismiss();
	}
	public void alertInput()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement input=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		input.click();
		driver.switchTo().alert().sendKeys("Jayashree");
		driver.switchTo().alert().accept();
	}
	
}

//In Alerts we can't get webelement or click ok