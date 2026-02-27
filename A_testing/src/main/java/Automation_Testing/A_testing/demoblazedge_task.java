package Automation_Testing.A_testing;

import org.openqa.selenium.edge.EdgeDriver;

public class demoblazedge_task {
	
		public static void main(String[] args) {
			
			
	
			
			System.setProperty("web.edge.driver.com","C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\A_testing\\driverresources\\msedgedriver.exe");
		    System.out.println("Configured edgedriver");
			
		    EdgeDriver driver=new EdgeDriver();
		    
		    driver.get("https://www.demoblaze.com/");
		    
		    
		    
		    
		}
		}

	

	


