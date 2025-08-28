package testngatt;

import org.testng.annotations.Test;

public class e {

	
	//time out: fix time limit for test case 
	
	@Test(timeOut=3000)
	public void t2() throws InterruptedException
	{
		Thread.sleep(4000);
		System.out.println("hi");
	}
}
