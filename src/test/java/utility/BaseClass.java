package utility;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass extends ListenersLogic
{
 
 @Parameters("browser")
 @BeforeMethod
 public void launch(String nameofbrowser)
 {
	 if(nameofbrowser.equals("edge"))
	 {
		 driver = new EdgeDriver();
		 
	 }
	 if(nameofbrowser.equals("chrome"))
	 {
		 driver = new ChromeDriver();
		 
	 }
	 driver.manage().window().maximize();
	 driver.get("https://www.amazon.com/");
 }
 @AfterMethod
 public void quit() throws InterruptedException
 {
	 
	 driver.quit();
 }
}
