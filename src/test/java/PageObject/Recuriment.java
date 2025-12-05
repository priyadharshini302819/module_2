package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Recuriment {
	public static WebDriver driver;
	loginPage login;
	
	public void loginPage() {
		
		login =new loginPage();
		
	}
	
	public void Recuriment() {
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']")).click();
	}
	public void keyword(String s) {
		driver.findElement(By.xpath("//input[@placeholder='Enter comma seperated words...']")).sendKeys(s);
	}
	public void add() {
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
	}
	

}
