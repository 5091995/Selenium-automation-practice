package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitExamples {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.leafground.com/waits.xhtml");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("//span[text()='Click']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement see=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='I am here']")));
		see.click();
		System.out.println(see.getText());
		WebElement hide=driver.findElement(By.xpath("//span[text()='I am about to hide']"));
		System.out.println(hide.getText());
		driver.findElement(By.xpath("//h5[text()='Wait for Visibility (1 - 10 Sec)']/following::span[text()='Click'][2]")).click();
		
		
		driver.findElement(By.xpath("//span[text()='Click First Button']")).click();
		WebDriverWait wait2=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement first=wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Click Second']")));
		first.click();
		
		WebElement text=driver.findElement(By.xpath("//span[text()='I am going to change!']"));
		System.out.println("Before clicking"+text.getText());
		
		WebElement text1=driver.findElement(By.xpath("//h5[text()='Wait for Visibility (1 - 10 Sec)']/following::span[text()='Click'][3]"));
		text1.click();
		System.out.println("After Clicking"+text.getText());
		
		
		
		

	}

}
