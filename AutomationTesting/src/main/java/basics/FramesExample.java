package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesExample 
{

	public WebDriver driver;
	
	public static void main(String[] args) 
	{
		FramesExample frames=new FramesExample();
		frames.frames();
	}
	public void frames()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		driver.manage().window().maximize();
		WebElement jmeter=driver.findElement(By.id("a077aa5e"));//getting the xpath for the frame screen.By searching iframe in the embedded screen
		driver.switchTo().frame(jmeter);//directly we can't click on this link so we switch to frame and access that link
		WebElement frames=driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));//we can't get perform actions on this webelement  for this embedded link
		frames.click();		
	}
}
//Frame-a page embedded inside another page/HTML code. Like for Youtube page present inside Guru99 page
//first find the webelement for the frame and then find the webelement for the page
//navigate to back won't work in single page i.e if webpages are opened in single browser.