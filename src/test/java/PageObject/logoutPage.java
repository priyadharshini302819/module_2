package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class logoutPage {
	public static WebDriver driver;
	loginPage login;
	logoutPage logout;
	
	
	public logoutPage() {
		login =new loginPage();
		logout =new logoutPage();
		
	}
	public void homePage() {
		login.loginPage();
		login.username("Admin");
		login.password("admin@123");
		login.loginButton();
		
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		
	}
	public void logout() {
		driver.findElement(By.linkText("Logout")).click();
	}

}
