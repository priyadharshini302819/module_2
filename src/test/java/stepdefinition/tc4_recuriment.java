package stepdefinition;

import java.io.IOException;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc4_recuriment extends ExtentReport{
	
	
	@Given("user enter the  details")
	
	public void user_enter_the_details() throws IOException {
	    
	    Screenshot.takeScreenshot(hooks.driver);
	}
	
	
		
//		Allure.step("Tess case pass");
//		Allure.addAttachment("Valid Login Failed", e.getMessage());
	@Then("display the results")
	public void display_the_result() {
		
		logger.log(LogStatus.PASS,"Test case pass");
	}	

}

