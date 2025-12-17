package package1.Project1;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
  WebDriver driver;
  @FindBy(xpath="//span[@class='nav-line-2 ']")
  private WebElement accountslist;//these webelements are used within this class, by its methods so make it private restricting the access(encapsulation)
  
  @FindBy(xpath= "//span[text()='Sign in']")
  private WebElement signin;
  
  @FindBy(id= "twotabsearchtextbox")
  private WebElement search;
  
  public void hoverOverOnAccountList(WebDriver driver) throws InterruptedException
  {
	  Actions a1 = new Actions(driver);
	  a1.moveToElement(accountslist).perform();
	  Thread.sleep(3000);
  }
  
  public void clickToSignIn()
  {
	  signin.click();
  }
  
  public void searchingProduct()
  {
	  search.sendKeys("shoes"+Keys.ENTER);
  }
  
  public HomePage(WebDriver driver)
  {
	  PageFactory.initElements(driver, this);
  }
}
