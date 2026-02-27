package Automation_Testing.A_testing;


	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	public class AnnotatinClass {
		

		    @Test
		    public void testA() {
		        System.out.println("-3");
		    }

		    @BeforeClass
		    public void testB() {
		        System.out.println("no prio");
		    }

		    @AfterClass
		    public void testC() {
		        System.out.println("-1");
		    }
		}






