package package1.Project1;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TestCase3_LoginSearchingAddingToCart extends BaseClass
{
	@Test(retryAnalyzer = RetryLogic.class)
	public void method()
	{
		
	}
}
