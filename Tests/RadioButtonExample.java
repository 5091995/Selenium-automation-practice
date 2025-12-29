package Tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonExample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.leafground.com/radio.xhtml");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//h5[text()='Your most favorite browser']/following::tr[1]/td[2]")).click();
		driver.findElement(By.xpath("//label[text()='Chennai']")).click();
		List<WebElement> list=driver.findElements(By.xpath("//h5[text()='Find the default select radio button']/following::td/label"));
		boolean isAnySelected = false;
		for (WebElement webElement : list) {
			if(webElement.isSelected());
			{
				isAnySelected = true;
				break;
			}
			
			}
		System.out.println(isAnySelected);
			

			
			
		}
		//driver.findElement(By.xpath("//h5[text()='Select the age group (only if not selected)']"));
		

	}


