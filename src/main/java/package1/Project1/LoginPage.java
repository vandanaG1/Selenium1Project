package package1.Project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	  @FindBy(name="email")
	  private WebElement username;
	  
	  @FindBy(id= "continue")
	  private WebElement continuebutton;
	  
	  @FindBy(id= "ap_password")
	  private WebElement password;
	  
	  @FindBy(id= "signInSubmit")
	  private WebElement signin;
	  
	  public void enterUsername() throws InterruptedException
	  {
		  Thread.sleep(2000);
		  username.sendKeys("vandana.h70@gmail.com"); 
	  }
	  public void clickToContinue()
	  {
		  continuebutton.click();
	  }
	  public void enterPassword()
	  {
		  password.sendKeys("Kmgay@123"); 
		  
	  }
	  
	  public void clickToSignIn()
	  {
		  signin.click();
		 
	  }
	  
	  public LoginPage(WebDriver driver)
	  {
		  PageFactory.initElements(driver, this);
	  }
}
