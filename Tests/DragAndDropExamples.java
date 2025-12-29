package Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropExamples {

	

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver=new ChromeDriver();
		    driver.navigate().to("https://www.leafground.com/drag.xhtml");
		    driver.manage().window().maximize();
		    
		    WebElement drag=driver.findElement(By.xpath("//span[text()='Drag and Drop']"));
		    Actions action=new Actions(driver);
		    action.dragAndDropBy(drag, 500, 0).release().build().perform();
		    
		    
		    List<WebElement> coloumn=driver.findElements(By.xpath("//table/thead/tr/th"));
		    action.clickAndHold(coloumn.get(0)).moveToElement(coloumn.get(1)).release(coloumn.get(1)).build().perform();
		 
		       
		    WebElement img=driver.findElement(By.xpath("//h4[text()='Resize Image']/following::img"));
		    
		    JavascriptExecutor js=(JavascriptExecutor)driver;
			 js.executeScript("arguments[0].scrollIntoView(true);",img);
			 
		    action.moveToElement(img).moveByOffset(100, 10).release().build().perform();
		   
		   
			// js.executeScript("window.scrollTo(0,document.body.scrollHeight);");//Bottom
		    //top
		    //js.executeScript("window.scrollTo(0,0)","");
			 
		    WebElement source=driver.findElement(By.xpath("//p[text()='Drag to target']"));
		    WebElement target=driver.findElement(By.xpath("//p[text()='Drop here']"));
		    action.dragAndDrop(source, target).build().perform();
		    Thread.sleep(6000);
		    //JavascriptExecutor js1=(JavascriptExecutor)driver;
		    //js.executeScript("window.scrollTo(0,document.body.scrollHeight);");//Bottom
		    List<WebElement> row=driver.findElements(By.xpath("//table/tbody/tr[@role='row']"));
		    
		    action.clickAndHold(row.get(1)).moveToElement(row.get(2)).release(row.get(2)).build().perform();
		    
		   
	}

}
