package testngdepd;

import org.testng.annotations.Test;

public class d2 {

	//dependsonGrous:  create connection between group and test cases 
	
	@Test(priority=0,groups="L")
	public void t1()
	{
		System.out.println("tc1");
	}
	
	@Test(priority=1,groups="L")
	public void t2()

	{
		System.out.println("tc2");
	}
	
	@Test(priority=2,dependsOnGroups="L")
	public void ab()
	{
		System.out.println("tc3");
	}
	//L: 2 psss    ab: pass
	// even 1 fail  ab : skipped
}
