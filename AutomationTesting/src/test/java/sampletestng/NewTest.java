package sampletestng;

import org.testng.annotations.Test;

public class NewTest 
{
  @Test(priority = 1)//we provided priority here to be executed first
  public void sampleTest() 
  {
	  System.out.println("Hello World");
  }
  @Test(priority=2)
  public void display()
  {
	  System.out.println("Hello Everyone!!!");//without @Test annotation this method won't execute.Later we added @Test and ran the program
  }
}

//Without main method we run the program @Test annotation.
//method runs as per alphabetical order. So first display runs and sampleTest runs
//first alphabetical order executes and later executes the method with priority
//to run individual methods we can use run present above the method Run
//Run all executes the whole program
//Under test-output from left side-->index.html-->right click open with web browser and we can see the methods are executed which are passed or failed
