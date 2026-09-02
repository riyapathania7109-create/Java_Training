package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Sel_8 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tranktechnologies.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions a=new Actions(driver);
		WebElement technology=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
		
		WebElement eCD=driver.findElement(By.xpath("//strong[text()=\"eCommerce Development\"]"));
		String eCD_list[]= {
				"(//a[@href=\"https://www.tranktechnologies.com/magento-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/codeigniter-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/big-commerce\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/cs-cart-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/nopcommerce-design-and-development-company\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/laravel-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/drupal-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/joomla-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/express-js-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/opencart-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/wordpress-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/shopify-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/node-js-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/woocommerce-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/prestashop-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/wix-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/react-js-development\"])[1]"
		};
		
		a.moveToElement(technology).perform();
		a.moveToElement(eCD).perform();
		
		for (int i=0;i<eCD_list.length;i++) {
			technology=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
			a.moveToElement(technology).perform();
			
			eCD=driver.findElement(By.xpath("//strong[text()=\"eCommerce Development\"]"));
			a.moveToElement(eCD).perform();
			
			WebElement menu=driver.findElement(By.xpath(eCD_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement technology1=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
		
		WebElement MAD=driver.findElement(By.xpath("//strong[text()=\"Mobile App Development\"]"));
		String MAD_list[]= {
				"(//a[@href=\"https://www.tranktechnologies.com/react-native-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/xamarin-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/flutter-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/swift-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/enterprise-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/kotlin-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/ionic-mobile-app-development\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/appointment-booking-development\"])[1]"
		};
		
		a.moveToElement(technology1).perform();
		a.moveToElement(MAD).perform();
		
		for (int i=0;i<MAD_list.length;i++) {
			technology1=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
			a.moveToElement(technology1).perform();
			
			MAD=driver.findElement(By.xpath("//strong[text()=\"Mobile App Development\"]"));
			a.moveToElement(MAD).perform();
			
			WebElement menu=driver.findElement(By.xpath(MAD_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement technology2=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
		
		WebElement AI=driver.findElement(By.xpath("//strong[text()=\"Artificial Intelligence\"]"));
		
		String AI_list[]= {
				
		};
		
		a.moveToElement(technology2).perform();
		a.moveToElement(AI).perform();
		
		for (int i=0;i<AI_list.length;i++) {
			technology2=driver.findElement(By.xpath("(//a[@href=\"#\"])[5]"));
			a.moveToElement(technology2).perform();
			
			AI=driver.findElement(By.xpath("//strong[text()=\"Artificial Intelligence\"]"));
			a.moveToElement(AI).perform();
			
			WebElement menu=driver.findElement(By.xpath(AI_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/about\"])[1]")).click();
		Thread.sleep(3000);
		driver.navigate().back();
		
		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/\"])[1]")).click();
		String blog_list[]= {
			"(//a[@href=\"https://www.tranktechnologies.com/blog/category/app-development/\"])[2]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/artificial-intelligence/\"]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/content-marketing/\"]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/crm-development/\"]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/digital-marketing/\"]",
			"(//a[@href=\"https://www.tranktechnologies.com/blog/category/ecommerce-development/\"])[5]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/email-marketing/\"]",
			"(//a[@href=\"https://www.tranktechnologies.com/blog/category/graphic-design/\"])[3]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/software-it-company/\"]",
			"//a[@href=\"https://www.tranktechnologies.com/blog/category/software-development/\"]",
			"(//a[@href=\"https://www.tranktechnologies.com/blog/category/ui-ux-design/\"])[5]",
			"(//a[@href=\"https://www.tranktechnologies.com/blog/category/web-development/\"])[5]"
		};
		
		for (int i=0;i<blog_list.length;i++) {
			
			WebElement menu=driver.findElement(By.xpath(blog_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			Thread.sleep(2000);
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		
		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/contact-us\"])[1]")).click();
		driver.findElement(By.xpath("(//input[@placeholder=\"Your Name\"])[2]")).sendKeys("Riya Pathania");
		driver.findElement(By.xpath("(//input[@placeholder=\"Your Mail\"])[2]")).sendKeys("riyapathania7109@gmail.com");
		driver.findElement(By.xpath("(//input[@placeholder=\"Enter OTP\"])[2]")).sendKeys("123");
		driver.findElement(By.xpath("(//input[@placeholder=\"Your Company\"])[2]")).sendKeys("XYZ");
		WebElement dropdown=driver.findElement(By.xpath("(//select[@name=\"service\"])[2]"));
		Select select=new Select(dropdown);
		select.selectByVisibleText("Others"); //imp for dropdown select option
		driver.findElement(By.xpath("(//input[@placeholder=\"Your Phone\"])[2]")).sendKeys("7719597309");
		driver.findElement(By.xpath("(//textarea[@placeholder=\"Message\"])[2]")).sendKeys("Hi TrankTechnologies");
		driver.findElement(By.xpath("(//input[@type=\"submit\"])[2]")).click();
		
		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/portfolio\"]")).click();
		Thread.sleep(3000);
		
		String list[]= {
				"//a[@href=\"https://www.tranktechnologies.com/web-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/cms-website-development-company\"]",
				"(//a[@href=\"https://www.tranktechnologies.com/ecommerce-web-development-company\"])[7]",
//				"//a[@href=\"https://www.tranktechnologies.com/website-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/custom-web-portal-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/ui-ux-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/mobile-app-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/responsive-web-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/brand-identity-design-services-company\"]",
				"(//a[@href=\"https://www.tranktechnologies.com/app-development-company\"])[1]",
				"//a[@href=\"https://www.tranktechnologies.com/ios-mobile-app-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/android-mobile-app-development-company\"]",
//				"//a[@href=\"https://www.tranktechnologies.com/android-app-development-company\"]",
//				"(//a[@href=\"https://www.tranktechnologies.com/app-development-company\"])[2]",
				"//a[@href=\"https://www.tranktechnologies.com/hybrid-mobile-app-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/cross-platform-mobile-app-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/progressive-web-app-development-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/graphic-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/logo-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/banner-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/packaging-design-company\"]",
				"//a[@href=\"https://www.tranktechnologies.com/business-cards-design-company\"]"
		};
		
		for (int i=0;i<list.length;i++) {
			WebElement menu=driver.findElement(By.xpath(list[i]));
			String text =menu.getText();
			System.out.println("Clicking: " + text);
			menu.click();
			Thread.sleep(2000);
//			System.out.println(text);
			driver.navigate().back();
			Thread.sleep(2000); 
			
		}
			
		
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/\"])[1]")).click();
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/category/app-development/\"])[2]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/artificial-intelligence/\"]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/content-marketing/\"]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/crm-development/\"]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/digital-marketing/\"]")).click();
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/category/ecommerce-development/\"])[5]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/email-marketing/\"]")).click();
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/category/graphic-design/\"])[3]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/software-it-company/\"]")).click();
//		driver.findElement(By.xpath("//a[@href=\"https://www.tranktechnologies.com/blog/category/software-development/\"]")).click();
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/category/ui-ux-design/\"])[5]")).click();
//		driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/blog/category/web-development/\"])[5]")).click();
		
		
		
		
		
		
		
//		WebElement eCD=driver.findElement(By.xpath("//strong[text()=\"eCommerce Development\"]"));
//		WebElement eCD1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/magento-development\"])[1]"));
//		WebElement eCD2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/codeigniter-development\"])[1]"));
//		WebElement eCD3=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/big-commerce\"])[1]"));
//		WebElement eCD4=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/cs-cart-development\"])[1]"));
//		WebElement eCD5=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/nopcommerce-design-and-development-company\"])[1]"));
//		WebElement eCD6=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/laravel-development\"])[1]"));
//		WebElement eCD7=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/drupal-development\"])[1]"));
//		WebElement eCD8=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/joomla-development\"])[1]"));
//		WebElement eCD9=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/express-js-development\"])[1]"));
//		WebElement eCD10=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/opencart-development\"])[1]"));
//		WebElement eCD11=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/wordpress-development\"])[1]"));
//		WebElement eCD12=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/shopify-development\"])[1]"));
//		WebElement eCD13=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/node-js-development\"])[1]"));
//		WebElement eCD14=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/woocommerce-development\"])[1]"));
//		WebElement eCD15=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/prestashop-development\"])[1]"));
//		WebElement eCD16=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/wix-development\"])[1]"));
//		WebElement eCD17=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/react-js-development\"])[1]"));
		
//		WebElement eCD_list[]= {eCD1,eCD2,eCD3,eCD4,eCD5,eCD6,eCD7,eCD8,eCD9,eCD10,eCD11,eCD12,eCD13,eCD14,eCD15,eCD16,eCD17};
//		for (int i=0;i<eCD_list.length;i++)
//		{
//			a.moveToElement(technology).perform();
//			a.moveToElement(eCD).perform();
//			eCD_list[i].click();
//			Thread.sleep(3000);
//			driver.navigate().back();
//		}
//		
//		WebElement MAD=driver.findElement(By.xpath("//strong[text()=\"Mobile App Development\"]"));
//		WebElement MAD1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/react-native-mobile-app-development\"])[1]"));
//		WebElement MAD2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/xamarin-mobile-app-development\"])[1]"));
//		WebElement MAD3=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/flutter-mobile-app-development\"])[1]"));
//		WebElement MAD4=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/swift-mobile-app-development\"])[1]"));
//		WebElement MAD5=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/enterprise-mobile-app-development\"])[1]"));
//		WebElement MAD6=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/kotlin-mobile-app-development\"])[1]"));
//		WebElement MAD7=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/ionic-mobile-app-development\"])[1]"));
//		WebElement MAD8=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/appointment-booking-development\"])[1]"));
//		
//		WebElement MAD_list[]= {MAD1,MAD2,MAD3,MAD4,MAD5,MAD6,MAD7,MAD8};
//		for (int i=0;i<MAD_list.length;i++)
//		{
//			a.moveToElement(technology).perform();
//			a.moveToElement(MAD).perform();
//			MAD_list[i].click();
//			Thread.sleep(3000);
//			driver.navigate().back();
//		}
//		
//		WebElement AI=driver.findElement(By.xpath("//strong[text()=\"Artificial Intelligence\"]"));
//		
//		WebElement AI_list[]= {};
//		for (int i=0;i<AI_list.length;i++)
//		{
//			a.moveToElement(technology).perform();
//			a.moveToElement(AI).perform();
//			AI_list[i].click();
//			Thread.sleep(3000);
//			driver.navigate().back();
//		}

	}

}
