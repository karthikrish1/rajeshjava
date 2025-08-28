package testngwaits_sync;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class t1 {
/*
 * webdriver synchronisaiton/testng waits
 * 
 * conditional
 * unconditional : implicitwiat
 * 
 * once it is declared all the code which is present after i will take the time limit
 * code is correct; if it executes within time limit it will proceed further, it will not wait for completion of timelimie
 * code is wrong: it will wait for the completion of time limit, then it will 
* 
 * 
 * */
	
	@Test
	public void hs()
	{

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 ChromeDriver driver= new ChromeDriver();
	driver.get("http://www.google.com");
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS); //5
	System.out.println(driver.getTitle());//5
	System.out.println(driver.getCurrentUrl());//5
	driver.navigate().refresh();//5
	driver.findElementByLinkText("anitha"); //5
	driver.quit();//5
	}
}
