package basics;

public class NavigationCommands extends BaseClass
{

	public static void main(String[] args) 
	{
		NavigationCommands navigation=new NavigationCommands();
		navigation.browserIntialization();
		navigation.navigationCommands();

	}
	public void navigationCommands()
	{
		driver.navigate().to("https://www.amazon.in/");//First opens the URL(Obsqura page and then navigates to Amazon's page)
		driver.navigate().back();//moving to previous page 
		driver.navigate().forward();//moving to forward page
		driver.navigate().refresh();//refreshing this page
	}

}
//moving from one page to another page