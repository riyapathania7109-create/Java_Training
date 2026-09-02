package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sel_6 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\web driver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Actions a=new Actions(driver);
		WebElement category=driver.findElement(By.xpath("//span[@id=\"categoriesBtn\"]"));
		
		WebElement FSD=driver.findElement(By.xpath("//a[text()=\"Full-Stack-Development\"]"));
		WebElement FSD1=driver.findElement(By.xpath("(//a[@href=\"/course/full-stack-with-nodejs-training-course-in-noida\"])[1]"));
		WebElement FSD2=driver.findElement(By.xpath("//a[@href=\"/course/python-full-stack-training-course-in-noida\"]"));
		WebElement FSD3=driver.findElement(By.xpath("(//a[@href=\"/course/java-full-stack-using-react-training-course-in-noida\"])[1]"));
		WebElement FSD4=driver.findElement(By.xpath("(//a[@href=\"/course/web-designing-training-course-in-noida\"])[1]"));
		WebElement FSD5=driver.findElement(By.xpath("//a[@href=\"/course/web-development-training-course-in-noida\"]"));
		WebElement FSD6=driver.findElement(By.xpath("//a[@href=\"/course/frontend-development-training-course-in-noida\"]"));
		WebElement FSD7=driver.findElement(By.xpath("(//a[@href=\"/course/angular-training-course-in-noida\"])[1]"));
		WebElement FSD8=driver.findElement(By.xpath("(//a[@href=\"/course/react-js-training-course-in-noida\"])[1]"));
		WebElement FSD9=driver.findElement(By.xpath("//a[@href=\"/course/data-structure-and-algorithm-training-course-in-noida\"]"));
		WebElement FSD10=driver.findElement(By.xpath("//a[@href=\"/course/mean-stack-development-training-course-in-noida\"]"));
		WebElement FSD11=driver.findElement(By.xpath("(//a[@href=\"/course/mern-stack-development-training-course-in-noida\"])[1]"));
		
		Thread.sleep(3000);
		WebElement DS=driver.findElement(By.xpath("//a[text()=\"Data Science\"]"));
		WebElement DS1=driver.findElement(By.xpath("(//a[@href=\"/course/business-analyst-training-course-in-noida\"])[1]"));
		WebElement DS2=driver.findElement(By.xpath("(//a[@href=\"/course/python-training-course-in-noida\"])[1]"));
		WebElement DS3=driver.findElement(By.xpath("(//a[@href=\"/course/data-analytics-using-python-training-course-in-noida\"])[1]"));
		WebElement DS4=driver.findElement(By.xpath("(//a[@href=\"/course/data-science-machine-learning-using-python-training-course-in-noida\"])[1]"));
		WebElement DS5=driver.findElement(By.xpath("(//a[@href=\"/course/machine-learning-using-python-training-course-in-noida\"])[1]"));
		WebElement DS6=driver.findElement(By.xpath("(//a[@href=\"/course/ai-using-python-training-course-in-noida\"])[1]"));
		
		WebElement ST=driver.findElement(By.xpath("(//a[text()=\"Software Testing\"])[1]"));
		WebElement ST1=driver.findElement(By.xpath("(//a[@href=\"/course/software-testing-training-course-in-noida\"])[1]"));
		WebElement ST2=driver.findElement(By.xpath("(//a[@href=\"/course/manual-testing-course-in-noida\"])[1]"));
		WebElement ST3=driver.findElement(By.xpath("(//a[@href=\"/course/automation-testing-course-in-noida\"])[1]"));
		WebElement ST4=driver.findElement(By.xpath("(//a[@href=\"/course/istqb-training-course-in-noida\"])[1]"));
		WebElement ST5=driver.findElement(By.xpath("(//a[@href=\"/course/manual-testing-course-in-noida\"])[2]"));
		
		WebElement CT=driver.findElement(By.xpath("//a[text()=\"Cloud Tools\"]"));
		WebElement CT1=driver.findElement(By.xpath("(//a[@href=\"/course/microsoft-azure-training-course-in-noida\"])[1]"));
		WebElement CT2=driver.findElement(By.xpath("(//a[@href=\"/course/devops-training-course-in-noida\"])[1]"));
		WebElement CT3=driver.findElement(By.xpath("(//a[@href=\"/course/aws-training-course-in-noida\"])[1]"));
		WebElement CT4=driver.findElement(By.xpath("(//a[@href=\"/course/cloud-computing-training-course-in-noida\"])[1]"));
		WebElement CT5=driver.findElement(By.xpath("(//a[@href=\"/course/salesforce-training-course-in-noida\"])[1]"));
		
		WebElement DM=driver.findElement(By.xpath("(//a[text()=\"Digital Marketing\"])[1]"));
		WebElement DM1=driver.findElement(By.xpath("(//a[@href=\"/course/digital-marketing-training-course-in-noida\"])[1]"));
		WebElement DM2=driver.findElement(By.xpath("//a[@href=\"/course/advance-digital-marketing-training-course-in-noida\"]"));
		WebElement DM3=driver.findElement(By.xpath("//a[@href=\"/course/seo-training-course-in-noida\"]"));
		
		WebElement JT=driver.findElement(By.xpath("//a[text()=\"Java Technology+\"]"));
		WebElement JT1=driver.findElement(By.xpath("(//a[@href=\"/course/java-training-course-in-noida\"])[1]"));
		WebElement JT2=driver.findElement(By.xpath("//a[@href=\"/course/java-for-beginners-training-course-in-noida\"]"));
		WebElement JT3=driver.findElement(By.xpath("//a[@href=\"/course/java-expert-training-course-in-noida\"]"));
		WebElement JT4=driver.findElement(By.xpath("//a[@href=\"/course/spring-boot-microservices-security-with-hibernate-training-course-in-noida\"]"));
		
		WebElement NS=driver.findElement(By.xpath("//a[text()=\"Network & Security\"]"));
		WebElement NS1=driver.findElement(By.xpath("//a[@href=\"/course/ethical-hacking-course-in-noida\"]"));
		WebElement NS2=driver.findElement(By.xpath("//a[@href=\"/course/cyber-security-training-course-in-noida\"]"));
		WebElement NS3=driver.findElement(By.xpath("//a[@href=\"/course/ccnp-training-course-in-noida\"]"));
		WebElement NS4=driver.findElement(By.xpath("//a[@href=\"/course/mcsa-training-course-in-noida\"]"));
		WebElement NS5=driver.findElement(By.xpath("//a[@href=\"/course/vmware-training-course-in-noida\"]"));
		
		WebElement PL=driver.findElement(By.xpath("//a[text()=\"Programming Language\"]"));
		WebElement PL1=driver.findElement(By.xpath("//a[@href=\"/course/c-with-data-structure-and-algorithm-training-course-in-noida\"]"));
		WebElement PL2=driver.findElement(By.xpath("//a[@href=\"/course/cpptraining-training-course-in-noida\"]"));
		WebElement PL3=driver.findElement(By.xpath("//a[@href=\"/course/net-4-months-training-course-in-noida\"]"));
		WebElement PL4=driver.findElement(By.xpath("//a[@href=\"/course/dotnet-full-stack-training-course-in-noida\"]"));
		WebElement PL5=driver.findElement(By.xpath("//a[@href=\"/course/r-programming-training-course-in-noida\"]"));
		
		WebElement CAD=driver.findElement(By.xpath("//a[text()=\"CAD Training\"]"));
		WebElement CAD1=driver.findElement(By.xpath("//a[@href=\"/course/autocad-training-course-in-noida\"]"));
		WebElement CAD2=driver.findElement(By.xpath("//a[@href=\"/course/cnc-programming-training-course-in-noida\"]"));
		
		WebElement GD=driver.findElement(By.xpath("(//a[text()=\"Graphic Designing\"])[1]"));
		WebElement GD1=driver.findElement(By.xpath("//a[@href=\"/course/graphic-designing-training-course-in-noida\"]"));
		WebElement GD2=driver.findElement(By.xpath("//a[@href=\"/course/uiux-training-course-in-noida\"]"));
		
//		a.moveToElement(category).perform();

		WebElement FSD_list[]= {FSD1,FSD2,FSD3,FSD4,FSD5,FSD6,FSD7,FSD8,FSD9,FSD10,FSD11};
		for (int i=0;i<FSD_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(FSD).perform();
			FSD_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		
		WebElement DS_list[]= {DS1,DS2,DS3,DS4,DS5,DS6};
		for (int i=0;i<DS_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(DS).perform();
			DS_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement ST_list[]= {ST1,ST2,ST3,ST4,ST5};
		for (int i=0;i<ST_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(ST).perform();
			ST_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement CT_list[]= {CT1,CT2,CT3,CT4,CT5};
		for (int i=0;i<CT_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(CT).perform();
			CT_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement DM_list[]= {DM1,DM2,DM3};
		for (int i=0;i<DM_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(DM).perform();
			DM_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement JT_list[]= {JT1,JT2,JT3,JT4};
		for (int i=0;i<JT_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(JT).perform();
			JT_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement NS_list[]= {NS1,NS2,NS3,NS4,NS5};
		for (int i=0;i<NS_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(NS).perform();
			NS_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement PL_list[]= {PL1,PL2,PL3,PL4,PL5};
		for (int i=0;i<PL_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(PL).perform();
			PL_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement CAD_list[]= {CAD1,CAD2};
		for (int i=0;i<CAD_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(CAD).perform();
			CAD_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		WebElement GD_list[]= {GD1,GD2};
		for (int i=0;i<GD_list.length;i++)
		{
			a.moveToElement(category).perform();
			a.moveToElement(GD).perform();
			GD_list[i].click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
	}
}
		
		
		
		

