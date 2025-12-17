package package1.Project1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import utility.BaseClass;
import utility.RetryLogic;
import utility.ListenersLogic;
@Listeners(ListenersLogic.class)
public class TestCase1_LoginToAmazon extends BaseClass
{
	@Test(retryAnalyzer = RetryLogic.class)
	public void withValidCredentials() throws InterruptedException 
	{
      HomePage homepage = new HomePage(driver);
      homepage.hoverOverOnAccountList(driver);
      homepage.clickToSignIn();
      
      WebElement username = driver.findElement(By.id("twotabsearchtextbox"));
      
      SoftAssert a1= new SoftAssert();
      a1.assertEquals(username.isDisplayed(), true);
      
      LoginPage loginpage = new LoginPage(driver);
      loginpage.enterUsername();
      loginpage.clickToContinue();
      loginpage.enterPassword();
      loginpage.clickToSignIn();
      
      WebElement accountname = driver.findElement(By.xpath("//span[text()='Hello, vandana']"));
      a1.assertEquals(accountname.getText(), "Hello, vandana");
      
      a1.assertAll();
      
      
	}
}
