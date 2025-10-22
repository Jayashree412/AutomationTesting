package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LocatorsClass extends BaseClass 
{	 
	public void idLocators()
	 {
		 WebElement messagefield= driver.findElement(By.id("single-input-field"));//By is a class.Id is a method inside the By class. Id is a unique field and mostly preferable
	 }
	public void classLocator()
	{
		WebElement classlocator=driver.findElement(By.className("form-control"));//Class can't be a unique attribute.
	}
	public void namelocator()
	{
		WebElement namelocator=driver.findElement(By.name("description"));//using name locator from HTML tag
	}
	public void linkTextLocator()
	{
		WebElement linktext=driver.findElement(By.linkText("Checkbox Demo"));//the links present in the page.
	}
	public void partialLinktext()
	{
		WebElement partial=driver.findElement(By.partialLinkText("Checkbox"));//partially providing the link's name from the page
	}
	public void cssSelector()//combinations of below
	{
		WebElement css=driver.findElement(By.cssSelector("input#single-input-field"));//CSS selector using tag and iD. Syntax-tag#id
		WebElement csstag=driver.findElement(By.cssSelector("input.form-control"));//CSS selector using tag and classname.Syntax-tag.classname
		WebElement cssattribute=driver.findElement(By.cssSelector("input[placeholder=Message]"));// CSS selector using tag and attribute.Syntax:tag[attributetype=attributevalue]
		WebElement cssclass=driver.findElement(By.cssSelector("input.form-control[placeholder=Message]"));//CSS selector using tag ,class and attribute. Syntax:tag.class[attributetype=attributevalue]
	}
	public void Xpath()
	{
		WebElement absolute=driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/div/div[2]/form/div[1]/input"));//Absolute Xpath
		WebElement relative=driver.findElement(By.xpath("//input[@placeholder='Enter Value']"));//Relative Xpath
		WebElement relativeone=driver.findElement(By.xpath("//input[@id='value-a']"));//Relative Xpath		
	}
	public void dynamicXpath()//we can use this method when any attribute values that can be provided partially as well
	{
		WebElement dynamicone=driver.findElement(By.xpath("//input[contains(@id,'single-input')])"));
		//syntax: //tagname[contains(@attributetype,'partialattibutevalue')]
	}
	public void textXpath()//sometimes there might be only text message only present for some attributes so we use textXpath
	{
		WebElement textXpath=driver.findElement(By.xpath("//button[text()='Show Message']"));
		//Syntax:-//tagname[text()='text present outside the tags i.e text message']
	}
	public void startswith()//sometimes attribute values changes after each refresh we can use this method.we can provide 
	//only the start of the attribute. 
	{
		WebElement startswith=driver.findElement(By.xpath("//input[starts-with(@id,'single')]"));
		//Syntax:-//tagname[starts-with(@attributetype,'partial text message')]
	}
	public void andMethod()//2 conditions should be true
	{
	WebElement andXpath=driver.findElement(By.xpath("//button[@id='button-one' and @class='btn btn-primary']"));
	//syntax: //tagname[@attributetype='attributevalue' and @attibutetype='attributevalue']
	}
	public void orMethod()//any one of the 2 conditions should be true
	{
	WebElement orXpath=driver.findElement(By.xpath("//button[@id='button-one' or @class='btn btn-primary']"));
	//syntax: //tagname[@attributetype='attributevalue' or @attibutetype='attributevalue']
	}
	public void axeschildMethod()//getting a child tag .
	{
	WebElement axeschild=driver.findElement(By.xpath("//a[@class='navbar-brand']//child::img[@alt='logo']"));
			//a[@class="navbar-brand"]--parent xpath
	//Syntax-//parenttagname[@attributetype='attributevalue']//child::childtagname[@attributetype='attributevalue']]
	}
	public void axesparentmethod()//getting a parent tag.
	{
	WebElement axesparent=driver.findElement(By.xpath("//button[@id='button-one']//parent::form"));	
	//Syntax-//childtagname[@attributetype='attributevalue'//parent::parent-tagname']
	}
	public void indexLocator()//if more than 2 attributes types are same if we need to use the correct one we use their index position. 
	{
	WebElement index=driver.findElement(By.xpath("(//input[@type='text'])[2]"));
	//Syntax:(//tagname[@attributetype='attributevalue'])[index position]
	}
	

}

//Types of Xpath-relative Xpath and Absolute Xpath
//Absolute Xpath- /html/body/section/div/div/div[2]/div[2]/div/div[2]/form/div[1]/input
//Disadvantage-Lengthy, can access root node(if we need to change any attribute it can cause failure)
//relative Xpath- Syntax:- //tagname[@attributetype='value']--in this // represents current node
//relative Xpath types-dynamic Xpath--contains(),textXpath(),startswith(),and(), or(),axeschild,axesparent and index
//axeschild and parent-Using child and parent tag we can access a attribute

















