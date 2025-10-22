package PractisePrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumLocators 
{
		public WebDriver driver;
		WebElement id=driver.findElement(By.id("main-search-input"));
		WebElement classs=driver.findElement(By.className("w-full bg-slate-100 border-transparent rounded-lg pl-12 pr-12 py-3 focus:ring-2 focus:ring-slate-300 focus:border-transparent transition"));
		WebElement name=driver.findElement(By.name("experience_level"));
		WebElement linktext=driver.findElement(By.linkText("Job Click History"));
		WebElement partialtext=driver.findElement(By.partialLinkText("Job Click"));
		WebElement CSSone=driver.findElement(By.cssSelector("button#main-search-btn"));
		WebElement CSStwo=driver.findElement(By.cssSelector("input.inlineField"));
		WebElement CSSthree=driver.findElement(By.cssSelector("input[name=total_experience]"));
		WebElement CSSfour=driver.findElement(By.cssSelector("input.inlineField[name=total_experience]"));
		WebElement absolutexpath=driver.findElement(By.xpath("/html/body/div[1]/div/section/div[1]/div[1]/div/form/div[1]/div[5]/div"));
		WebElement relativexpath=driver.findElement(By.xpath("//button[@class='btn-register']"));
		WebElement dynamic=driver.findElement(By.xpath("//button[contains(@class,'btn btn-view btn-sm button1')]"));
		WebElement textXpath=driver.findElement(By.xpath("//button[text()='View & Apply']"));
		WebElement startsWith=driver.findElement(By.xpath("//button[starts-with(@id,'job_posted')]"));
		WebElement andMethod=driver.findElement(By.xpath("//button[@class='dropdown-toggle addFilterToggleBtn' and @id='team_sizeFilterDropDownMenu']"));
		WebElement orMethod=driver.findElement(By.xpath("//button[@class='dropdown-toggle addFilterToggleBtn' or @id='team_sizeFilterDropDownMenu']"));
		WebElement Axeschild=driver.findElement(By.xpath("//button[@class='bookmarkIconBtn aggregator']//child::[svg@xmlns='http://www.w3.org/2000/svg']"));
		WebElement index=driver.findElement(By.xpath("(//input[@class='form-control'])[2]"));

}	


//tag#id
//tag.classname
//tag[attributetype=attributevalue]
//tag.class[attributetype=attributevalue]
// //tagname[@attributetype='value']