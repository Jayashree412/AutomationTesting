package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	public WebDriver driver;
	
	public LoginPage(WebDriver driver)//Constructor is created here.this driver is from DemoProjectBaseClass
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);//PageFactory is a Class. init Element means-initialize elements. 
 	}
	@FindBy(xpath="//input[@id='loginform-username']") WebElement username;//FindBy is for element initilization
	@FindBy(xpath="//input[@id='loginform-password']") WebElement password;
	@FindBy(xpath="//button[text()='Login']") WebElement loginbutton;
	public void enterUsernameAndPassword(String usernamefield,String passwordfield)
	{
		username.sendKeys(usernamefield);
		password.sendKeys(passwordfield);
	}
	public void clickOnLoginButton()
	{	
		WebDriverWait explicitwait=new WebDriverWait(driver, Duration.ofSeconds(20));//We provide for particular element before an action to be performed
		explicitwait.until(ExpectedConditions.elementToBeClickable(loginbutton));//We provided the waiting seconds and we're providing the wait until the given time
		//methodname.until(classname.reason(arguments));
		loginbutton.click();
	}
	
}