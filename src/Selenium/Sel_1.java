package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel_1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\web driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Riya");
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("Pathania");
		driver.findElement(By.xpath("//textarea[@ng-model=\"Adress\"]")).sendKeys("BRS Nagar Ldh");
		driver.findElement(By.xpath("//input[@ng-model=\"EmailAdress\"]")).sendKeys("riyapathania7109@gmail.com");
		driver.findElement(By.xpath("//input[@ng-model=\"Phone\"]")).sendKeys("7719597309");
		driver.findElement(By.xpath("//input[@value=\"FeMale\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Male\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Cricket\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Movies\"]")).click();
		driver.findElement(By.xpath("//input[@value=\"Hockey\"]")).click();
		
		
		

	}

}
