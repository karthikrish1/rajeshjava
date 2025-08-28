package testngannotations;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class a1 {
/*
 *before test:   run before all the test cases started its execution
 *after test:    run after all the test cases finished its execution
 *
 *before class:  run after before test 
 *after class:   run before after test 
 * 
 * befre method:  run before each test case 
 * after method:  run after each test case
 * 
 * before test:  visiting  
 *   before class: max 
 *       before method: refresh   : titletc1   afteremthod  : deleting cookies 
 *       before method: refresh   tc2 : click  aftermethod  : deleting cookies 
 *    after class: getting url
 * after test : closing 
 * 
 * 
 * 
 * */
	ChromeDriver driver;
	@BeforeTest
	public void bt()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		
	 driver = new ChromeDriver();
	    driver.get("http:\\www.google.com");
	}
	
	@AfterTest
	public void at()
	{
		driver.close();
	}
	
	@BeforeClass
	public void bc()
	{
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void ac()
	{
		System.out.println(driver.getCurrentUrl());
	}
	
	@BeforeMethod
	public void bm()
	{
		driver.navigate().refresh();
	}
	
	@AfterMethod
	public void am()
	{
		driver.manage().deleteAllCookies();
	}
	
	@Test(priority=0, description="fetching title")
	public void t1()
	{
		System.out.println(driver.getTitle());
	}
	
	@Test(priority=1, description="clicking on an element ")
	public void t2()
	{
		driver.findElementByLinkText("Images").click();
	}
}
