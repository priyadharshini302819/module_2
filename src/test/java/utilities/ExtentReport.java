package utilities;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class ExtentReport {
	
	 public static ExtentReports extent;
	    public static ExtentTest logger;
	    
	    
	    @BeforeSuite
	    public void startTest()
	    {
	        extent = new ExtentReports("C:\\Users\\Administrator\\Desktop\\module_2\\module2\\reports\\report1.html",true);
	    }
	    
	    @AfterSuite
	    public void endTest()
	    {
	    	extent.flush();
	    	extent.close();
	    }

}
