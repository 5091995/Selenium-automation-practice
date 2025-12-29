package Tests;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

public class ButtonExamples {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.leafground.com/button.xhtml");
		WebElement click=driver.findElement(By.xpath("//span[text()='Click']"));
		click.click();
		String Title=driver.getTitle();
		System.out.println(Title);
		driver.navigate().back();
		WebElement find =driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt92\"]"));
		if(find.isDisplayed());
		{
			System.out.println("Disabled");
		}
		
		WebElement location=driver.findElement(By.xpath("//span[text()='Submit']"));
		Point xypoint=location.getLocation();
		System.out.println(xypoint.getX());
		System.out.println(xypoint.getY());
		
		System.out.println("LOCATION"+location.getLocation());
		
		WebElement colourbutton=driver.findElement(By.xpath("//span[text()='Save']"));
		String colour=colourbutton.getCssValue("background");
		System.out.println("COLOUR:"+colour);
		
		WebElement measure=driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt98\"]"));
		int h=measure.getSize().height;
		int w=measure.getSize().width;
		System.out.println("Height:"+h+","+"Width:"+w);
		
		Actions action=new Actions(driver);
		WebElement mouseaction=driver.findElement(By.xpath("//button/span[text()='Success']"));
		String before=mouseaction.getCssValue("background-color");
		action.moveToElement(mouseaction).perform();
		WebElement mouseactionafter=driver.findElement(By.xpath("//button/span[text()='Success']"));
		String after=mouseactionafter.getCssValue("background-color");
		if(before.equals(after))
		{
			System.out.println("Colour not changed");
		}
		else
			System.out.println("colour changed");
		
		WebElement img=driver.findElement(By.xpath("//span[text()='Image']"));
		img.click();
		img.click();
		
		List<WebElement > button=driver.findElements(By.xpath("//div/h5[text()='How many rounded buttons are there?']/following::button"));
		int count=button.size();
		System.out.println(count);
		
		
		
		
		
		
		

	}

}
