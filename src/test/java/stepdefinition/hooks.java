package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
		public static WebDriver driver;
		
		@Before
		public void start() {
			driver=new EdgeDriver();
			hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
		}
		@After
		public void end() {
			driver.quit();
		}
	
	}


