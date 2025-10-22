package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDown extends BaseClass
{

	public static void main(String[] args)
	{
		DropDown dropdown=new DropDown();
		dropdown.browserIntialization();
		dropdown.dropDown();
	}
	public void dropDown()
	{
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement dropdownone=driver.findElement(By.xpath("//select[@id='single-input-field']"));
		Select select=new Select(dropdownone);//An Object is created for the drop down WebElement
		select.selectByIndex(2);//select by Index position of the value
		select.selectByVisibleText("Green");//select by text, i.e by taking the text message from HTML code
		select.selectByValue("Red");//select by value i.e:-taking the value from the attribute value
	}
}//select class for handling dropdown in selenium
//to select values from dropdown there are 3 ways
//By index position, visible text and by value