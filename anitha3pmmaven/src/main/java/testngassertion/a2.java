package testngassertion;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class a2 {

	@Test
	public void hs()
	{

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 ChromeDriver driver= new ChromeDriver();
	driver.get("http://www.google.com");//1
	SoftAssert s= new SoftAssert();
	s.assertEquals(driver.getTitle(), "yahhooo");//fail
	s.assertNotEquals(driver.getTitle(), "yahhooo");
	WebElement ele = driver.findElementByLinkText("Images");
	s.assertTrue(ele.isDisplayed());//pass
	s.assertFalse(ele.isSelected());//pass
	
	driver.quit();
	s.assertAll();
	}
}
