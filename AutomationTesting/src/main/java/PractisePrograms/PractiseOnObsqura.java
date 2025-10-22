package PractisePrograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PractiseOnObsqura 
{
	public WebDriver driver;
	
	public static void main(String[] args) 
	{
		PractiseOnObsqura obs=new PractiseOnObsqura();
		obs.navigate();
		//obs.alert();
		//obs.checkbox();
		//obs.actions();
		obs.tableread();

	}
	public void navigate()
	{
		driver=new ChromeDriver();
		driver.get("https://selenium.qabible.in/index.php");
		driver.manage().window().maximize();
	}
	public void alert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement accept=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		accept.click();
		driver.switchTo().alert().sendKeys("Hello");
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();
	}	
	public void checkbox()
	{
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		List<WebElement> multiple=driver.findElements(By.xpath("//input[@class='check-box-list']"));
		for(WebElement check:multiple)
		{
			check.click();
		}
	}
	public void actions()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement drag=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action=new Actions(driver);
		action.moveToElement(drag).click();
		action.doubleClick(drag).perform();
		WebElement drop=driver.findElement(By.id("mydropzone"));
		action.dragAndDrop(drag, drop).build().perform();
	}
	public void tableread()
	{	
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement table1=driver.findElement(By.xpath("//table[@id='dtBasicExample']"));
		System.out.println(table1.getText());
		System.out.println("***********************************");
		WebElement table2=driver.findElement(By.xpath("//table[id='dtBasicExample']/tbody/tr[3]"));
		//("//table[@id='dtBasicExample']/tbody/tr[5]"))
		System.out.println(table2.getText());
		System.out.println("***********************************");	
	}

}
