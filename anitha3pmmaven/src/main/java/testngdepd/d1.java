package testngdepd;

import org.testng.annotations.Test;

public class d1 {

	//dependsnOnMethods:  create connection between test cases 
	
	@Test(priority=0)
	public void visiin()
	{
		System.out.println("visiting");
	}
	
	@Test(priority=1, dependsOnMethods="visiin")
	public void lg()
	{
		System.out.println("lg");
	}
}

//visi-pass   lg: pass
// visit-fail  lg: skip
