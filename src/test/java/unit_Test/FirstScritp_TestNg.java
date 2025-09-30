package unit_Test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstScritp_TestNg {

	
		
		@Test
		public void firstTest()
		{
			Reporter.log("Frame Starts",true);
		}
		
		@Test
		public void secondTest()
		{
			Reporter.log("Frame Ends",false);
		}
		


}
