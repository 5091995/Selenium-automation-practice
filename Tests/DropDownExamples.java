package Tests;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownExamples {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.leafground.com/select.xhtml");
		WebElement select=driver.findElement(By.className("ui-selectonemenu"));
		Select option=new Select(select);
		List<WebElement> options=option.getOptions();
		System.out.println(options.size());
		for(int i=0;i<options.size();i++)
		{
			if(i==1 || i==3)
			{
				options.get(i).click();
			}
				
		}
		
		
		
		WebElement country=driver.findElement(By.xpath("//h5[text()='Choose your preferred country.']//following::div[@class='grid formgrid']"));
		
		Select coun=new Select(country);
		coun.selectByIndex(3);
		
		WebElement cty=driver.findElement(By.xpath("//h5[text()='Confirm Cities belongs to Country is loaded']/following::select[1]"));
		Select ct=new Select(cty);
		ct.selectByValue("Chennai");
		
		
		
		
		driver.findElement(By.xpath("//button[@type='button']")).click();
		
		List<WebElement> select1=driver.findElements(By.xpath("//span[@role='listbox']/ul/li"));
		System.out.println(select1.size());
		for (WebElement webElement : select1) {
		if(webElement.getText().equals("Selenium WebDriver"))
		{
			webElement.click();
			break;
		}
		}
		
	     
		WebElement choose=driver.findElement(By.xpath("//h5[text()='Choose language randomly']/following::select[1]"));
		Select lan=new Select(choose);
		lan.selectByValue("Tamil");
		
		WebElement choose1=driver.findElement(By.xpath("//div[@role='combobox']/following::select"));
		Select lan1= new Select(choose1);
		lan1.selectByIndex(2);
		
		
		
		
		
		
		
		

	}

}
