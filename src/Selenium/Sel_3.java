package Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel_3 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\web driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.xpath("//a[@href=\"#OKTab\"]")).click();
		driver.findElement(By.xpath("//button[@onclick=\"alertbox()\"]")).click();
		Alert a=driver.switchTo().alert();
		a.accept();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@href=\"#CancelTab\"]")).click();
		driver.findElement(By.xpath("//button[@onclick=\"confirmbox()\"]")).click();
		a.dismiss();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@href=\"#Textbox\"]")).click();
		driver.findElement(By.xpath("//button[@onclick=\"promptbox()\"]")).click();
		a.sendKeys("Riya Pathania");
		a.accept();
		
		driver.quit();
		

	}

}
