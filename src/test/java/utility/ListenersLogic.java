package utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersLogic implements ITestListener
{
	public static WebDriver driver;
	  public static String fornmatForDate()
	   {
		   Date d1= new Date();
		   Date d2= new Date(d1.getTime());
		   String format1 = d2.toString();
		   System.out.println(d2);//Wed Dec 10 18:13:35 EST 2025
		   String date = format1.substring(8,10);
		   String month = format1.substring(4,7);
		   String year = format1.substring(format1.length()-4);
		   String hour = format1.substring(11,13);
		   String min = format1.substring(14,16);
		   String sec = format1.substring(17,19);
		   String format2 = date+" "+month+" "+year+" "+hour+" "+min+" "+sec;
		   return format2; 
	   }
	   	 
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		 String TestCaseName = result.getTestClass().getName();
		 
	    TakesScreenshot ts	=(TakesScreenshot)driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    File destination = new File("C:\\Users\\padal\\eclipse-workspace\\Project1\\screenshots\\pass\\"+ TestCaseName+fornmatForDate()+".png");
	    try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    //can be done using below class as well
	    /*try {
			FileUtils.copyFile(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		 String TestCaseName = result.getTestClass().getName();
		TakesScreenshot ts	=(TakesScreenshot)driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    File destination = new File("C:\\Users\\padal\\eclipse-workspace\\Project1\\screenshots\\fail"+ TestCaseName+fornmatForDate()+".png");
	    try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
