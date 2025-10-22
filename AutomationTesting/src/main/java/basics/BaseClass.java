package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass 
{
	public WebDriver driver;//globally declaring the WebDriver Interface with a variable driver
	
	public static void main(String[] args) 
	{
		BaseClass baseclass=new BaseClass();
		baseclass.browserIntialization();
		baseclass.quitAndClose();
	}
	public void browserIntialization()
	{
		driver=new ChromeDriver();//initializing the chrome
		driver.get("https://selenium.qabible.in/index.php");//getting this URL using Getmethod(objname.methodname).Get is an abstract method inside an interface class
		driver.manage().window().maximize();//maximizing the window of the browser
		//driver=new EdgeDriver();//initializing the Edge
		//driver=new FirefoxDriver();//initializing the Firefox
	}
	public void quitAndClose()
	{
		//driver.close();//Last opened web page is only closed.Only single page is closed
		driver.quit();//the whole browser or all the opened pages in windows are closed
	}
}
//ChromeDriver-webdriver implements this interface--used to launch the chrome browser
