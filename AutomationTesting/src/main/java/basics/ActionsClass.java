package basics;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass extends BaseClass
{
	public static void main(String[] args) 
	{
		ActionsClass actionclass=new ActionsClass();
		actionclass.browserIntialization();
		actionclass.dragAndDrop();
	}
	public void dragAndDrop()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragdrop=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action=new Actions(driver);//creating a object for actions class. Driver handles all actions so we pass driver
		action.moveToElement(dragdrop).click();//to click the element and to be dragged
		action.doubleClick(dragdrop).perform();//to perform double click on the webelement we use doubleclick method and perform method
		WebElement dropp=driver.findElement(By.id("mydropzone"));
		action.dragAndDrop(dragdrop, dropp).build().perform();//action method using drag and drop(the objects are passed;Build is for sequence of execution;perform to execute the actions)		
	}
}

//Actions class use for mouse actions such as drag and drop