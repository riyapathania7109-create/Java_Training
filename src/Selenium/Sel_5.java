package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sel_5 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\web driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/#google_vignette");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		WebElement frame=driver.findElement(By.xpath("(//iframe[@class=\"demo-frame\"])[1]"));
		driver.switchTo().frame(frame);
		WebElement img1=driver.findElement(By.xpath("//img[@alt=\"The peaks of High Tatras\"]"));
		WebElement img2=driver.findElement(By.xpath("//img[@alt=\"The chalet at the Green mountain lake\"]"));
		WebElement img3=driver.findElement(By.xpath("//img[@alt=\"Planning the ascent\"]"));
		WebElement img4=driver.findElement(By.xpath("//img[@alt=\"On top of Kozi kopka\"]"));
		WebElement trash=driver.findElement(By.xpath("//div[@id=\"trash\"]"));
		
		WebElement img_list[]= {img1,img2,img3,img4};
		for(int i=0;i<img_list.length;i++) {
			Actions a=new Actions(driver);
			a.dragAndDrop(img_list[i], trash).perform();
		}
//		Actions a=new Actions(driver);
//		
//		a.dragAndDrop(img1, trash).perform();
//		a.dragAndDrop(img2, trash).perform();
//		a.dragAndDrop(img3, trash).perform();
//		a.dragAndDrop(img4, trash).perform();
//		

	}

}
