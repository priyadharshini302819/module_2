package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.ExtentReport;

public class LeaveManagement extends ExtentReport{
	
	public static WebDriver driver;
	
	
	public void leave() {
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']")).click();
	}
	public void empname(String s) {
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("priya");
	}
	public void subunit() {
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).sendKeys("123");
	}

}
