package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Sel_7 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--ignore-certificate-errors");
		options.setAcceptInsecureCerts(true);
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tranktechnologies.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions a=new Actions(driver);
		WebElement vertical=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
		
		WebElement T=driver.findElement(By.xpath("//strong[text()=\"Trading\"]"));
		String T_list[]= {
    "(//a[text()=\"Stock Trading\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/algo-trading-app-development-company\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/paper-trading-app-development-company\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/custom-trading-software-development-company\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/cfd-trading-app-development-company\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/webportal-trading-development\"])[1]",
    "(//a[@href=\"https://www.tranktechnologies.com/stock-trading-development-in-massachusetts\"])[1]"
		};
		a.moveToElement(vertical).perform();
		a.moveToElement(T).perform();
		
		for (int i=0;i<T_list.length;i++) {
			vertical=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
			a.moveToElement(vertical).perform();
			
			T=driver.findElement(By.xpath("//strong[text()=\"Trading\"]"));
			a.moveToElement(T).perform();
			
			WebElement menu=driver.findElement(By.xpath(T_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement vertical1=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
		WebElement R=driver.findElement(By.xpath("//strong[text()=\"Retail and Ecommerce\"]"));
		String R_list[]= {
				"(//a[@href=\"https://www.tranktechnologies.com/ecommerce-web-development-company\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/ecommerce-app-development\"])[1]"
		};
		a.moveToElement(vertical1).perform();
		a.moveToElement(R).perform();
		
		for (int i=0; i<R_list.length;i++) {
			vertical1=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
			a.moveToElement(vertical1).perform();
			
			
			R=driver.findElement(By.xpath("//strong[text()=\"Retail and Ecommerce\"]"));
			a.moveToElement(R).perform();
			
			WebElement menu=driver.findElement(By.xpath(R_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement vertical2=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
		WebElement H=driver.findElement(By.xpath("//strong[text()=\"Healthcare\"]"));
		String H_list[]= {
				"(//a[@href=\"https://www.tranktechnologies.com/diet-and-nutrition-app-developement\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/health-tracking-app\"])[1]"
		};
		
		a.moveToElement(vertical2).perform();
		a.moveToElement(H).perform();
		
		for (int i=0;i<H_list.length;i++) {
			vertical2=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
			a.moveToElement(vertical2).perform();
			
			H=driver.findElement(By.xpath("//strong[text()=\"Healthcare\"]"));
			a.moveToElement(H).perform();
			
			WebElement menu=driver.findElement(By.xpath(H_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement vertical3=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
		WebElement F=driver.findElement(By.xpath("//strong[text()=\"Fintech\"]"));
		String F_list[]= {
				"(//a[@href=\"https://www.tranktechnologies.com/pos-software-development-company\"])[1]",
				"(//a[@href=\"https://www.tranktechnologies.com/cryptocurrency-mobile-app-development-company\"])[1]"
		};
		
		a.moveToElement(vertical3).perform();
		a.moveToElement(F).perform();
		
		for (int i=0;i<F_list.length;i++) {
			
			vertical3=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
			a.moveToElement(vertical3).perform();
			
			F=driver.findElement(By.xpath("//strong[text()=\"Fintech\"]"));
			a.moveToElement(F).perform();
			
			WebElement menu=driver.findElement(By.xpath(F_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
		}
		
		WebElement vertical4=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
		WebElement C=driver.findElement(By.xpath("//strong[text()=\"Custom App\"]"));
		String C_list[]= {
			"(//a[@href=\"https://www.tranktechnologies.com/desktop-application-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/hrm-application-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/travel-mobile-app-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/dating-app-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/usa/custom-crm-development-company-usa\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/custom-crm-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/erp-app-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/e-learning-mobile-app-development-company\"])[1]",
			"(//a[@href=\"https://www.tranktechnologies.com/real-estate-mobile-app-development-company\"])[1]"
		};
		
		a.moveToElement(vertical4).perform();
		a.moveToElement(C).perform();
		
		for (int i=0;i<C_list.length;i++) {
			
			vertical4=driver.findElement(By.xpath("(//a[@href=\"#\"])[2]"));
			a.moveToElement(vertical4).perform();
			
			C=driver.findElement(By.xpath("//strong[text()=\"Custom App\"]"));
			a.moveToElement(C).perform();
			
			WebElement menu=driver.findElement(By.xpath(C_list[i]));
			
			String text=menu.getText();
			
			menu.click();
			
			System.out.println(text);
			
			driver.navigate().back();
			}
		
		
		
		
//		WebElement T1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/stock-trading-mobile-app-development-company\"])[1]"));
//		WebElement T2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/algo-trading-app-development-company\"])[1]"));
//		WebElement T3=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/paper-trading-app-development-company\"])[1]"));
//		WebElement T4=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/custom-trading-software-development-company\"])[1]"));
//		WebElement T5=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/cfd-trading-app-development-company\"])[1]"));
//		WebElement T6=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/webportal-trading-development\"])[1]"));
//		WebElement T7=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/stock-trading-development-in-massachusetts\"])[1]"));
//		
//		WebElement R=driver.findElement(By.xpath("//strong[text()=\"Retail and Ecommerce\"]"));
//		WebElement R1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/ecommerce-web-development-company\"])[2]"));
//		WebElement R2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/ecommerce-app-development\"])[1]"));
//		
//		WebElement H=driver.findElement(By.xpath("//strong[text()=\"Healthcare\"]"));
//		WebElement H1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/diet-and-nutrition-app-developement\"])[1]"));
//		WebElement H2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/health-tracking-app\"])[1]"));
//		
//		WebElement F=driver.findElement(By.xpath("(//a[@href="https://www.tranktechnologies.com/fintech-mobile-app-development-company"])[1]"));
//		WebElement F1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/pos-software-development-company\"])[1]"));
//		WebElement F2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/cryptocurrency-mobile-app-development-company\"])[1]"));
//		
//		WebElement C=driver.findElement(By.xpath("//strong[text()=\"Custom App\"]"));
//		WebElement C1=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/desktop-application-development-company\"])[1]"));
//		WebElement C2=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/hrm-application-development-company\"])[1]"));
//		WebElement C3=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/travel-mobile-app-development-company\"])[1]"));
//		WebElement C4=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/dating-app-development-company\")[1]]"));
//		WebElement C5=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/usa/custom-crm-development-company-usa\"])[1]"));
//		WebElement C6=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/custom-crm-development-company\"])[1]"));
//		WebElement C7=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/erp-app-development-company\"])[1]"));
//		WebElement C8=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/e-learning-mobile-app-development-company\"])[1]"));
//		WebElement C9=driver.findElement(By.xpath("(//a[@href=\"https://www.tranktechnologies.com/real-estate-mobile-app-development-company\"])[1]"));
//		
//		a.moveToElement(vertical).perform();

//		WebElement T_list[]= {T1,T2,T3,T4,T5,T6,T7};
//		for (int i=0;i<T_list.length;i++)
//		{
//			a.moveToElement(vertical).perform();
//			a.moveToElement(T).perform();
//			T_list[i].click();
//			driver.navigate().back();
//		}
//		
//		WebElement R_list[]= {R1,R2};
//		for (int i=0;i<R_list.length;i++)
//		{
//			a.moveToElement(vertical).perform();
//			a.moveToElement(R).perform();
//			R_list[i].click();
//			driver.navigate().back();
//		}
//		
//		WebElement H_list[]= {H1,H2};
//		for (int i=0;i<H_list.length;i++)
//		{
//			a.moveToElement(vertical).perform();
//			a.moveToElement(H).perform();
//			H_list[i].click();
//			driver.navigate().back();
//		}
//		
//		WebElement F_list[]= {F1,F2};
//		for (int i=0;i<T_list.length;i++)
//		{
//			a.moveToElement(vertical).perform();
//			a.moveToElement(F).perform();
//			F_list[i].click();
//			driver.navigate().back();
//		}
//		
//		WebElement C_list[]= {C1,C2,C3,C4,C5,C6,C7,C8,C9};
//		for (int i=0;i<C_list.length;i++)
//		{
//			a.moveToElement(vertical).perform();
//			a.moveToElement(C).perform();
//			C_list[i].click();
//			driver.navigate().back();
//		}
		
		
	}

}
