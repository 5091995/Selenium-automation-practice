package Tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {
public static void main(String[] args) throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.navigate().to("https://www.leafground.com/alert.xhtml");
	driver.manage().window().maximize();
	//1
	driver.findElement(By.xpath("//span[text()='Show']")).click();
	Alert alert=driver.switchTo().alert();
	alert.accept();
	//2
	Thread.sleep(5000);
	driver.findElement(By.xpath("//h5[text()=' Alert (Confirm Dialog)']/following::button")).click();
	Alert conformAlert=driver.switchTo().alert();
	conformAlert.accept();
	//3
	
	driver.findElement(By.xpath("//h5[text()='Sweet Alert (Simple Dialog)']/following::span[text()='Show'][1]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[text()='Dismiss']")).click();
	
	//4
	//driver.findElement(By.xpath("//h5[text()='Sweet Modal Dialog']/preceding::span[text()='Show'][1]")).click();
	
//	driver.findElement(By.xpath("//span[text()='Modal Dialog (Sweet Alert)']/following::a[1]")).click();
	

	//5
	Thread.sleep(5000);
	WebElement name=driver.findElement(By.xpath("//h5[text()=' Alert (Prompt Dialog)']/following::span[text()='Show'][1]"));
	name.click();
	Alert nameAlert=driver.switchTo().alert();
	nameAlert.sendKeys("Divya");
	nameAlert.accept();
	//6
	Thread.sleep(5000);
	driver.findElement(By.xpath("//span[text()='Delete']")).click();
	driver.findElement(By.xpath("//span[text()='Yes']")).click();
	//Alert deleteAlert=driver.switchTo().alert();
	//deleteAlert.dismiss();
	
	//7
	Thread.sleep(5000);
	driver.findElement(By.xpath("//h5[text()='Minimize and Maximize']/following::span")).click();
	driver.findElement(By.xpath("//span[text()='Min and Max']/following::a[2]")).click();
	
	
	
}
}
