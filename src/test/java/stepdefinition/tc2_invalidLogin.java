package stepdefinition;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc2_invalidLogin extends ExtentReport {
	

	public tc2_invalidLogin()  {
		logger=extent.startTest("Test case 1");
	}

	@Given("user enter the invalid details")
	
	public void user_enter_the_invalid_details() throws IOException {
	    
	    Screenshot.takeScreenshot(hooks.driver);
	}
	
	@When("user enter the wrong email {String} and password {String}")
	public void When_user_enter_the_wrong_email_and_password() {
		
//		Allure.step("Tess case pass");
//		Allure.addAttachment("Valid Login Failed", e.getMessage());
	}
	@Then("display the error message")
	public void display_the_error_message() {
		
		logger.log(LogStatus.FAIL,"Test case Fail");
	}	
	

}






