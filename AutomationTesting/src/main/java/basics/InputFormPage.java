package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class InputFormPage extends BaseClass
{

	public static void main(String[] args) 
	{
		InputFormPage baseclass=new InputFormPage();
		baseclass.browserIntialization();
		baseclass.enterMessageField();

	}
	public void enterMessageField()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement messagefield=driver.findElement(By.id("single-input-field"));
		messagefield.sendKeys("Hello Selenium");
		WebElement buttonone=driver.findElement(By.id("button-one"));
		buttonone.click();
	}
	public void close()
	{
		driver.quit();
	}
	
}

//sendkeys-to enter any data type we use sendkeys. for any input we use
//to click we use click method