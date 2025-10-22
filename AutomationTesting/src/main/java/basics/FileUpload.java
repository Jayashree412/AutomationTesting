package basics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload 
{	
	public WebDriver driver;

	public static void main(String[] args) throws AWTException 
	{
		FileUpload fileupload=new FileUpload();
		//fileupload.navigate();
		//fileupload.fileupload();
		fileupload.robotmethod();
	}
	public void navigate()
	{
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
	}
	public void fileupload()
	{
		WebElement choose=driver.findElement(By.id("file-upload"));
		choose.sendKeys("C:\\Users\\jshre\\Pictures\\Image.png");
		WebElement upload=driver.findElement(By.id("file-submit"));	
		upload.click();
	}
	public void robotmethod() throws AWTException
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
		WebElement selectpdf=driver.findElement(By.xpath("//span[text()='Select PDF file']"));
		selectpdf.click();
		StringSelection stringselection=new StringSelection("C:\\Users\\jshre\\Documents\\Jay Documents\\Baby Pass.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection,null);//getDefaultToolkit,getSystemClipboard to copy the content into clipboard and in setcontents we provide the path to be copied
		Robot robot=new Robot();//created a object for robot class 
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);//pressing the control key
		robot.keyPress(KeyEvent.VK_V);//pressing the V key to paste
		robot.keyRelease(KeyEvent.VK_CONTROL);//pressing to release the control key
		robot.keyRelease(KeyEvent.VK_V);//pressing to release the V key to paste
		robot.keyPress(KeyEvent.VK_ENTER);//pressing the enter key
		robot.keyRelease(KeyEvent.VK_ENTER);//releasing the enter key
	}

}
//For File upload-we use send keys and robot class
//Robot class is mainly used for keyboard actions
//string selection class- to choose the file via robot class
//VK-virtual keys