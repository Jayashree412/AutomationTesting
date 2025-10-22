package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckBox extends BaseClass
{

	public static void main(String[] args) 
	{
		CheckBox obj=new CheckBox();
		obj.browserIntialization();
		obj.checkBox();
		//obj.radioButton();

	}
	public void checkBox()
	{
		
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkboxOne=driver.findElement(By.id("check-box-one"));
		//checkboxOne.click();
		List<WebElement> checkboxtwo=driver.findElements(By.xpath("//input[@class='check-box-list']"));
		for(WebElement boxes:checkboxtwo)
		{
			boxes.click();
		}
	}
	public void radioButton()
	{
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement radio=driver.findElement(By.id("inlineRadio1"));
		radio.click();
		driver.close();
	}

}
//print hello in all input fields of input form page
//get total of value a and value b