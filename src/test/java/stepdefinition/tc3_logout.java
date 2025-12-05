package stepdefinition;

import java.io.IOException;

import PageObject.logoutPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import utilities.Screenshot;

public class tc3_logout {
	logoutPage logout1;
	public tc3_logout() {
		 logout1=new logoutPage();
	}

	
	@Given("user in the home page")
	
	public void user_in_the_home_page() throws IOException {
	    logout1.homePage();
	    Screenshot.takeScreenshot(hooks.driver);
	}
	
	@When("click the logout button")
	public void Then_click_the_logout_button() {
		logout1.logout();
		
//		Allure.step("Tess case pass");
//		Allure.addAttachment("Valid Login Failed", e.getMessage());
	}
	
}




