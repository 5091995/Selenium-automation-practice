package Tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExample {

	public static void main(String[] args) {
		
    WebDriver driver=new ChromeDriver();
    driver.navigate().to("https://www.leafground.com/frame.xhtml");
    
    driver.switchTo().frame(0);
    WebElement clickMe=driver.findElement(By.xpath("//button[text()='Click Me']"));
    clickMe.click();
    driver.switchTo().defaultContent();
    
    
   List<WebElement> countFrame=driver.findElements(By.tagName("iframe"));
   
	 int count=countFrame.size();
	System.out.println(count);

    
    driver.switchTo().defaultContent();
    
    
    driver.switchTo().frame(1);
    driver.switchTo().frame("frame2");
    WebElement nestedFrame=driver.findElement(By.xpath("//button[text()='Click Me']"));
    nestedFrame.click();
    

	}

}
