package stepdefinition;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ExtentReport;
import utilities.Screenshot;

public class tc1_validLogin extends ExtentReport{
	
		public tc1_validLogin() {
			logger=extent.startTest("Test case 1");
		}
		
		@Given("user enter the valid details")
		
		public void user_enter_the_valid_details() throws IOException {
		    
		    Screenshot.takeScreenshot(hooks.driver);
		}
		
		@When("user enter the email {String} and password {String}")
		public void When_user_enter_the_email_and_password() {
			
//			Allure.step("Tess case pass");
//			Allure.addAttachment("Valid Login Failed", e.getMessage());
		}
		@Then("enter into the home page")
		public void enter_into_the_home_page() {
			
			logger.log(LogStatus.PASS,"Test case pass");
		}	
}


//import com.relevantcodes.extentreports.LogStatus;

