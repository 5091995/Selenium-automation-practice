package Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextExample {
public static void main(String args[]) throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://www.leafground.com/input.xhtml");
	driver.findElement(By.xpath("//input[@placeholder='Babu Manickam']")).sendKeys("Divya");
	driver.findElement(By.xpath("//input[@value='Chennai']")).sendKeys(",India");
	WebElement check=driver.findElement(By.xpath("//input[@placeholder='Disabled']"));
	if(check.isDisplayed())
	{
		System.out.println("yes ,Disabled");
		
	}
	else
	{
		System.out.println("No,Enabled");
		}
	driver.findElement(By.xpath("//input[@value='Can you clear me, please?']")).clear();
	
	
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,500)");
	
	WebElement text=driver.findElement(By.xpath("//input[@value='My learning is superb so far.']"));
	
	String Text1=text.getAttribute("value");
	
	System.out.println(Text1);
	
	
	Thread.sleep(3000);
	WebElement email=driver.findElement(By.xpath("//input[@placeholder='Your email and tab']"));
	email.sendKeys("maymailid02@gmail.com");
	email.sendKeys(Keys.TAB);
	driver.findElement(By.xpath("//textarea[@placeholder='About yourself']")).sendKeys("Hi");
	js.executeScript("window.scrollBy(500,0)");
	WebElement check1=driver.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div[2]/div/form/div/div[1]/input"));
	check1.sendKeys(Keys.ENTER);
	WebElement error=driver.findElement(By.xpath("//span[text()='Age is mandatory']"));
	String errormsg=error.getText();
	System.out.println(errormsg);
	
	WebElement conform=driver.findElement(By.xpath("//*[@id=\"j_idt106:float-input\"]"));
	conform.click();
	
	
	
	
	
	
	

	
	
	
	
	
	
			
			
	
}
}
