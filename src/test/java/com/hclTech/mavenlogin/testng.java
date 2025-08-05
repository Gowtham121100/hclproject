package com.hclTech.mavenlogin;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
public class testng {
	WebDriver driver;
	@BeforeSuite
	public void launch() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\b.gowtham\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	       WebDriver driver = new ChromeDriver();
	       driver.get("https://www.saucedemo.com/");
	       driver.manage().window().maximize();
	}
	@Test
	public void testcase() {
		driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		
	}
	

}
