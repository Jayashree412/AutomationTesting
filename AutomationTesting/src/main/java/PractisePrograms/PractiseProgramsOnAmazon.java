package PractisePrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PractiseProgramsOnAmazon 
{
	public WebDriver driver;
	
	public static void main(String[] args) 
	{
		PractiseProgramsOnAmazon practise=new PractiseProgramsOnAmazon();
		practise.navigation();
		//practise.commands();
		//practise.radioButton();
		//practise.searchitem();
		//practise.checkbox();
		practise.alert();
	}
	public void navigation()
	{
		driver=new ChromeDriver();
		driver.get("https://selenium.qabible.in/index.php");
		driver.manage().window().maximize();
		//driver.navigate().to("https://www.flipkart.com/");
		//driver.navigate().back();
	}
	public void commands()
	{
		String url=driver.getTitle();
		System.out.println(url);
		System.out.println("**************");
		String currenturl=driver.getCurrentUrl();
		System.out.println(currenturl);
		System.out.println("**************");
		String pagesource=driver.getPageSource();
		System.out.println(pagesource);
		System.out.println("**************");
	}
	public void radioButton()
	{	
		driver.navigate().to("https://www.amazon.in/customer-preferences/edit?ie=UTF8&preferencesReturnUrl=%2F&ref_=topnav_lang");
		WebElement radio=driver.findElement(By.xpath("(//i[@class='a-icon a-icon-radio'])[2]"));
		radio.click();
	}	
	public void checkbox()
	{	
		driver.navigate().to("https://www.amazon.in/gp/cart/view.html?ref_=nav_top_cart");
		WebElement checkbox=driver.findElement(By.xpath("(//div[@class='a-checkbox a-checkbox-fancy sc-item-check-checkbox-selector sc-list-item-checkbox'])[2]"));
		checkbox.click();
	}
	public void searchitem()
	{
		WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
		search.sendKeys("Pampers diapers");
		WebElement searchclick=driver.findElement(By.id("nav-search-submit-button"));
		searchclick.click();
	}
	public void dropdown()
	{
		WebElement dropdown=driver.findElement(By.xpath("(//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]"));
		dropdown.click();
		Select select=new Select(dropdown);
		select.selectByValue("Your Wish List");	
	}
	public void alert()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement alertone=driver.findElement(By.className("btn btn-success"));
		alertone.click();
		driver.switchTo().alert().accept();
	}
	

}
