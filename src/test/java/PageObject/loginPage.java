package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import stepdefinition.hooks;

public class loginPage {
	public static WebDriver driver;
	loginPage login;
	
	public void loginPage() {
		
		login =new loginPage();
		
	}
	
	public void username(String username) {
		driver.findElement(By.name("username")).sendKeys(username);
	}
	public void password(String password) {
		driver.findElement(By.name("password")).sendKeys(password);
	}
	public void loginButton() {
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	}
	
	

}
