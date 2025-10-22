package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageLogoutAction 
{
	public WebDriver driver;

	public HomePageLogoutAction(WebDriver driver) 
	{

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@class='dropdown-toggle']") WebElement account;
	@FindBy(xpath="//a[@class='logout-btn']") WebElement logoutbutton;
	
	public void accountclick()
	{
		account.click();
	}
	public void logoutclick()
	{
		logoutbutton.click();
	}
}	




