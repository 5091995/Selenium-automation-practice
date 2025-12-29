package Tests;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingExample {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.leafground.com/window.xhtml");
		driver.manage().window().maximize();
		
		String oldWindow=driver.getWindowHandle();
		WebElement open=driver.findElement(By.xpath("//span[text()='Open']"));
		open.click();
		Set<String> newWindow=driver.getWindowHandles();
		for (String string : newWindow) {
			driver.switchTo().window(string);
		}
		driver.switchTo().window(oldWindow);
		
		
		
		
		WebElement openMultiple=driver.findElement(By.xpath("//span[text()='Open Multiple']"));
		openMultiple.click();
		int count=driver.getWindowHandles().size();
		System.out.println(count);
		
		
		WebElement closeWindow=driver.findElement(By.xpath("//span[text()='Close Windows']"));
		closeWindow.click();
		Set<String> window=driver.getWindowHandles();
		{
			for (String allwindow : window) {
				if(!allwindow.equals(oldWindow));
				{
					driver.switchTo().window(allwindow);
					driver.close();
				}
			}
		}
	
		
		
		
		
		
		
		
		
	
	
	
	}
	
}
