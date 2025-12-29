package Tests;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LinksExample {
public static void main(String args[]) throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://www.leafground.com/link.xhtml;jsessionid=node015m44d9n3aljn14397rhasicgi8165018.node0");
	driver.findElement(By.xpath("//a[text()='Go to Dashboard']")).click();
	driver.navigate().back();
WebElement text=	driver.findElement(By.linkText("Find the URL without clicking me."));

String getlink=text.getAttribute("href");
System.out.println(getlink);

Thread.sleep(3000);
WebElement broken=driver.findElement(By.linkText("Broken?")) ;
broken.click();
String title=driver.getTitle();
if(title.contains("404"))
{
	System.out.println("Page is broken");
}
else
	System.err.println("It is good");
driver.navigate().back();
driver.findElement(By.xpath("//a[text()='Go to Dashboard']")).click();
driver.navigate().back();
List<WebElement>totallinks =driver.findElements(By.tagName("a")) ;
int size=totallinks.size();
System.out.println("Total link size:"+size);

driver.close();
	
	//driver.close();
}
}
