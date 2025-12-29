package Tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchExamples {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.google.com/");
	
		driver.findElement(By.name("q")).sendKeys("Jobs in UAE");
		List<WebElement> list=driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		
		for (WebElement text1 : list) {
			String text =text1.getText();
					if(text.contains("female"));
			{
				text1.click();
			
			}
			
		}
		
		
		
		
		
	}
}
