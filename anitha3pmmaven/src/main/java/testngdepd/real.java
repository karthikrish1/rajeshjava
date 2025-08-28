package testngdepd;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class real {
	ChromeDriver driver;
	@Test(priority=0,description="visiting google",groups="Anitha")
	public void vi()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 driver= new ChromeDriver();
	driver.get("http://www.google.com");//1
	
	}
	
	@Test(priority=1,description="maximsing  google",groups="Anitha")
	public void max()
	{driver.manage().window().maximize();
	}
	
	@Test(priority=2,description="refreshing google",invocationCount=3,groups="Anitha")
	public void refresh()
	{
		driver.navigate().refresh();
	}
	
	@Test(priority=3,description="clicking on Images",dependsOnGroups="Anitha")
	public void clicking()
	{
		driver.findElementByLinkText("Images").click();
	}
	
	@Test(priority=4,description="closing google",timeOut=4000,dependsOnGroups="Anitha")
	public void closing()
	{
		driver.quit();
	}
}
