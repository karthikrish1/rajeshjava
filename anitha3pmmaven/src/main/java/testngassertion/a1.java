package testngassertion;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(testnglistener.l1.class)
public class a1 {
	/*assertion: technque where we will be comparing actual result with obtained result
	 * 
	 * hard : provided by assert builtin
	 *        static in nature
	 * soft  : provded by softassert
	 *        nonstatic in nature 
	 *        assertAll()
	 * 
	 * 
	 * assertEquals(actual, expected)
	 * assertNotEquals(actual, expected)
	 * assertTrue(condition)
	 * assertFalse(condition)
	* 
	 * */
	
	@Test
	public void hs()
	{

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 ChromeDriver driver= new ChromeDriver();
	driver.get("http://www.google.com");//1
	//Assert.assertEquals(driver.getTitle(), "yahhooo");
	Assert.assertNotEquals(driver.getTitle(), "yahhooo");
	WebElement ele = driver.findElementByLinkText("Images");
	Assert.assertTrue(ele.isDisplayed());//pass
	Assert.assertFalse(ele.isSelected());//pass
	
	driver.quit();
	}

}
