package testngwaits_sync;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class t2 {

	/*
	 * explicit wait: conidtional sync
	 * 
	 * create an object for webdriver wait class
	 * pass driver instance and time limit as input
	 * ca;; untill method
	 * call the conditions 
	 * 
	 * 
	 * 
	 * 
	 * code is correct; if it executes within time limit it will proceed further, it will not wait for completion of timelimie
	 * code is wrong: it will wait for the completion of time limit, then it will 
	*/ 
	
	@Test
	public void hs()
	{

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	 ChromeDriver driver= new ChromeDriver();
	driver.get("http://www.google.com");
	WebDriverWait w= new WebDriverWait(driver,5);
	//w.until(ExpectedConditions.titleIs("yahoo"));//5
	//w.until(ExpectedConditions.titleContains("oo"));//5
	
	//alert
	//w.until(ExpectedConditions.alertIsPresent());//5
	
	// visibility of an element
	//w.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Images"))); 
	
	//visibility of more elements
	//w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.tagName("img")));
	
	// element is clickable or not
	w.until(ExpectedConditions.elementToBeClickable(By.linkText("Images")));
	}
}
