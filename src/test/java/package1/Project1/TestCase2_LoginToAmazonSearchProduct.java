package package1.Project1;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TestCase2_LoginToAmazonSearchProduct extends BaseClass
{
  @Test(retryAnalyzer = RetryLogic.class)
 public void withValidCredentials() throws InterruptedException
 {
	 HomePage homepage = new HomePage(driver);
     homepage.hoverOverOnAccountList(driver);
     homepage.clickToSignIn();
     
     LoginPage loginpage = new LoginPage(driver);
     loginpage.enterUsername();
     loginpage.clickToContinue();
     loginpage.enterPassword();
     loginpage.clickToSignIn();
     
     homepage.searchingProduct();
 }
}
