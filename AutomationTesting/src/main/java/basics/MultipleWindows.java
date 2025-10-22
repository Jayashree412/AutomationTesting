package basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindows 
{
public WebDriver driver;
	public static void main(String[] args) 
	{
		MultipleWindows obj=new MultipleWindows();
		obj.method1();

	}
	public void method1()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/");//parent window
		driver.manage().window().maximize();
		WebElement contactus=driver.findElement(By.xpath("//h1[text()='CONTACT US']"));
		contactus.click();
		WebElement loginportal=driver.findElement(By.xpath("//h1[text()='LOGIN PORTAL']"));
		loginportal.click();
		String parent=driver.getWindowHandle();//parent window
		System.out.println(parent);
		Set<String> multiplewindow=driver.getWindowHandles();//multiple windows
		//System.out.println(multiplewindow);
		String title="";//globally declaring
		for(String allwindows:multiplewindow)//for each loop to ignore the parent ID from all windows
		{
			if(!allwindows.equals(parent))//check all windows and exclude the parent window
			{
				System.out.println(allwindows);
				driver.switchTo().window(allwindows);//to switch to all windows to get the title
				//System.out.println(driver.getTitle());
				title=driver.getTitle();//to get the title and store it in title variable declared globally
			}
			if(title.equals("WebDriver | Contact Us"))
			{
				WebElement firstname=driver.findElement(By.name("first_name"));
				firstname.sendKeys("Jayashree");
			}
			if(title.equals("WebDriver | Login Portal"))
			{	
				WebElement username=driver.findElement(By.xpath("//input[@id='text']"));
				username.sendKeys("shree");	
			}
		}	
	}

}
//GetWindowHandle and GetWindowHandles-To handle the multiple windows
//Getwindowhandle-to handle the single window in this case parent window
//GetWindowHandles-to handle multiple windows 
//navigate to-from one URL to another URL
//get(URL) means only one window needs to be loaded
//List--will not take duplicate values and Set won't get duplicated
