package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TableHandling extends BaseClass 
{
	public static void main(String[] args) 
	{
		TableHandling table=new TableHandling();
		table.browserIntialization();
		table.readFullData();
		System.out.println("***********************************************");
		table.readSingleRow();
		System.out.println("***********************************************");
		table.toGetSingleValue();
		System.out.println("***********************************************");
		table.toGetParticularcolumn();
		System.out.println("***********************************************");
		table.searchFromTable();
	}
	public void readFullData()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement table=driver.findElement(By.xpath("//table[@id='dtBasicExample']"));
		System.out.println(table.getText());//to get complete data from the table
	}
	public void readSingleRow()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement row=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[5]"));//to the particular value from the row we use this.
		//syntax /tablebody/tablerow[row's position]
		System.out.println(row.getText());
	}
	public void toGetSingleValue()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement column=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[5]/td[1]"));//to get particular value from a particular row
		//syntax /tablebody/tablerow[row's position]/tabledata[values'position]
		System.out.println(column.getText());
	}
	public void toGetParticularcolumn()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		List<WebElement> col=driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[3]"));//to get particular column from a table
		//syntax /tablebody/tablerow/tabledate[column's position] 
		for(WebElement coll:col)
		{
			System.out.println(coll.getText());
		}	
	}
	public void searchFromTable()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		String input="Junior Technical Author";
		List<WebElement> search=driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[2]"));//to check whether the provided string is present in this column
		for(WebElement find:search)
		{
			if(find.getText().equals(input))
			{
				System.out.println(find.getText());
			}
			
		}
	}
	
	
}

//to table data or page heading we use getText method