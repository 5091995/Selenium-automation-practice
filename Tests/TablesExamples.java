package Tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TablesExamples {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.leafground.com/table.xhtml;jsessionid=node098hp3fr25zibjadcnpyamy2l8562913.node0");
		List<WebElement> row=driver.findElements(By.tagName("tr"));
		System.out.println(row.size());
		List<WebElement> coloumn=driver.findElements(By.tagName("th"));
		System.out.println(coloumn.size());
	
				System.out.println(driver.findElement(By.xpath("//tr[5]/td[4]")).getText());
			
			
		}
		

	}


