package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sel_9 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.kamera-express.nl/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//button[@class=\"is--regular\"]")).click();
		driver.findElement(By.xpath("(//span[@data-v-75a5fd6c])[3]")).click();
		driver.findElement(By.xpath("(//button[@class=\"sf-button\"])[2]")).click();
		driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("riyapathania7109@gmail.com");
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("riya2704");
		driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"btn_login\"]")).click();
		driver.findElement(By.xpath("//a[@href=\"#Producten-tab\"]")).click();
		driver.findElement(By.xpath("//a[@href=\"#foto\"]")).click();
		driver.findElement(By.xpath("//a[@href=\"producten/foto/fotocamera\"]")).click();
		
		
//		Actions a=new Actions(driver);
//		
//		WebElement Producten=driver.findElement(By.xpath("(//span[@data-v-9b33d53a])[7]"));
//		
//		WebElement P=driver.findElement(By.xpath("(//span[@data-v-a92836fc])[1]"));
//		String P_list[]= {
//				"(//strong[@data-v-0bede918])[1]",
//				"(//a[@href=\"/systeemcamera\"])[1]",
//				"(//a[@href=\"/spiegelreflexcamera\"])[1]",
//				"(//a[@href=\"/compact-camera\"])[1]",
//				"(//a[@href=\"/bridge-camera\"])[1]",
//				"(//a[@href=\"/middenformaat-camera\"])[1]",
//				"(//a[@href=\"/meetzoekercamera\"])[1]",
//				"(//a[@href=\"/analoge-camera\"])[1]",
//				"(//a[@href=\"/instant-polaroid-camera\"])[1]",
//				"(//a[@href=\"/wegwerpcamera\"])[1]",
//				"(//a[@href=\"/onderwatercamera\"])[1]",
//				
//				"(//strong[@data-v-0bede918])[2]",
//				"(//a[@href=\"/alle-geheugenkaarten\"])[1]",
//				"(//a[@href=\"/camerariem\"])[1]",
//				"(//a[@href=\"/zoekeraccessoire\"])[1]",
//				"(//a[@href=\"/afstandsbediening-camera-accessoires\"])[1]",
//				"(//a[@href=\"/cameragrips\"])[1]",
//				"(//a[@href=\"/camera-flitsers\"])[1]",
//				"(//a[@href=\"/onderwaterbehuizing\"])[1]",
//				"(//a[@href=\"/film-fotorolletje-tape\"])[1]",
//				"(//a[@href=\"/doka-benodigdheden\"])[1]",
//				"(//a[@href=\"/outdoor-accessoires\"])[1]",
//				"(//a[@href=\"/camera-accu\"])[1]",
//				"//a[@href=\"/producten/foto/foto/camera-accessoires\"]",
//				
//				"(//a[@href=\"/top-10-systeemcameras\"])[1]",
//				"(//a[@href=\"/top-10-spiegelreflexcameras\"])[1]",
//				"(//a[@href=\"/top-10-compactcameras\"])[1]",
//				"(//a[@href=\"/top-10-analoge-camera's\"])[1]",
//				
//				"(//a[@href=\"/fotoservice\"])[1]",
//				"(//a[@href=\"/verhuur\"])[1]",
//				"(//a[@href=\"/inruilen\"])[1]",
//				
//				"(//a[@href=\"/producten/top-10/top-10-cameras\"])[1]",
//				"(//a[@href=\"/outlet-camera\"])[1]"
//		};
//		
//		a.moveToElement(Producten).perform();
//		a.moveToElement(P).perform();
//		
//		for (int i=0;i<P_list.length;i++) {
//			Producten=driver.findElement(By.xpath("(//span[@data-v-9b33d53a])[7]"));
//			a.moveToElement(Producten).perform();
//			
//			P=driver.findElement(By.xpath("(//span[@data-v-a92836fc])[1]"));
//			a.moveToElement(P).perform();
//			
//			WebElement menu=driver.findElement(By.xpath(P_list[i]));
//			
//			String text=menu.getText();
//			
//			menu.click();
//			
//			System.out.println(text);
//			
//			driver.navigate().back();
//		}
		
		
		
		
		
		
		
		
//		WebElement P1=driver.findElement(By.xpath("//a[@href=\"#foto\"]"));
//		WebElement P2=driver.findElement(By.xpath("//a[@href=\"producten/foto/fotocamera\"]"));
//		WebElement P3=driver.findElement(By.xpath("//a[@href=\"systeemcamera\"]"));
//		WebElement P4=driver.findElement(By.xpath("//a[@href=\"spiegelreflexcamera\"]"));
//		WebElement P5=driver.findElement(By.xpath("//a[@href=\"compact-camera\"]"));
//		WebElement P6=driver.findElement(By.xpath("//a[@href=\"bridge-camera\"]"));
//		WebElement P7=driver.findElement(By.xpath("//a[@href=\"middenformaat-camera\"]"));
//		WebElement P8=driver.findElement(By.xpath("//a[@href=\"meetzoekercamera\"]"));
//		WebElement P9=driver.findElement(By.xpath("//a[@href=\"analoge-camera\"]"));
//		WebElement P10=driver.findElement(By.xpath("//a[@href=\"instant-polaroid-camera\"]"));
//		WebElement P11=driver.findElement(By.xpath("//a[@href=\"wegwerpcamera\"]"));
//		WebElement P12=driver.findElement(By.xpath("//a[@href=\"onderwatercamera\"]"));
		
//		WebElement P13=driver.findElement(By.xpath("//a[@href=\"producten/foto/foto/camera-accessoires\"]"));
//		WebElement P14=driver.findElement(By.xpath("(//a[@href=\"alle-geheugenkaarten\"])[1]"));
//		WebElement P15=driver.findElement(By.xpath("(//a[@href=\"camera-accu\"])[1]"));
//		WebElement P16=driver.findElement(By.xpath("//a[@href=\"camera-flitsers\"]"));
//		WebElement P17=driver.findElement(By.xpath("//a[@href=\"afstandsbediening-camera-accessoires\"]"));
//		WebElement P18=driver.findElement(By.xpath("//a[@href=\"cameragrips\"]"));
//		WebElement P19=driver.findElement(By.xpath("//a[@href=\"camerariem\"]"));
//		WebElement P20=driver.findElement(By.xpath("//a[@href=\"zoekeraccessoire\"]"));
//		WebElement P21=driver.findElement(By.xpath("//a[@href=\"zoekeraccessoire\"]"));
//		WebElement P22=driver.findElement(By.xpath("//a[@href=\"outdoor-accessoires\"]"));
//		WebElement P23=driver.findElement(By.xpath("//a[@href=\"film-fotorolletje-tape\"]"));
//		WebElement P24=driver.findElement(By.xpath("//a[@href=\"doka-benodigdheden\"]"));
//		WebElement P25=driver.findElement(By.xpath("(//a[@href=\"producten/foto/foto/camera-accessoires\"])[2]"));
		
//		WebElement P_list[]= {P1,P2,P3};
//		for (int i=0;i<P_list.length;i++)
//		{
//			a.moveToElement(P).perform();
//			a.moveToElement(P1).perform();
//			P_list[i].click();
//			driver.navigate().back();
//		}
//		
		
		
		
		
		

	}

}
