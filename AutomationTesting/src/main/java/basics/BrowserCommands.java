package basics;

public class BrowserCommands extends BaseClass
{
	public static void main(String[] args) 
	{
		BrowserCommands commands=new BrowserCommands();
		commands.browserIntialization();//parent method
		commands.browserCommands();
	}
	public void browserCommands()
	{
		String title=driver.getTitle();//return type method which returns as String.Getting the title of the URL mentioned in first program
		System.out.println(title);
		String currentURL=driver.getCurrentUrl();//getting the currentURL
		System.out.println(currentURL);
		String pageSource=driver.getPageSource();//webpage HTML code is retrieved here
		System.out.println(pageSource);
	}
}
//Pagesource-HTML code

