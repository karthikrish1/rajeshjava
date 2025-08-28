package p1;

import org.testng.annotations.Test;

public class c2 {
//testcase: @Test
	//default ordr: alphabetical order
	
	//priority:  arrange the tst case in a particular order
	//description:  add short notes on test cases
	
	//groups: group the test cases
	//invocation count : run same test case for multiple time 
	
	//enabled=false
	
	@Test(priority=0,description="first",groups="A", invocationCount=5,enabled=false)
	public void a1()
	{
		System.out.println("Test case 1");
	}
	
	@Test(priority=1,groups="A")
	public void mn()
	{
		System.out.println("test case 2");
	}
	
	@Test(priority=2,description="last",groups="B")
	public void a3()
	{
		System.out.println("test case 3");
	}
}
