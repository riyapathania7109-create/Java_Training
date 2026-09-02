package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Sel_2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\web driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.findElement(By.xpath("//a[@id=\"signin2\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"sign-username\"]")).sendKeys("Riya Pathaniaa");
		driver.findElement(By.xpath("//input[@id=\"sign-password\"]")).sendKeys("Riya1234");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick=\"register()\"]")).click();
		}

}
