package Automation_Testing.A_testing;


	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeGroups;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	public class annotationafterbefore {
		@AfterTest
	void first()
	{
		System.out.println("first test case");
	}
	@BeforeTest
	void second()
	{
		System.out.println("second test case");
	}
	@Test(groups = {"smoke"})
	void three()
	{
		System.out.println("test case");
	}
	}


