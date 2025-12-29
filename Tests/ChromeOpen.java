package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeOpen {
public static void main(String args[])
{
	WebDriver driver=new ChromeDriver();
	driver.get("http:\\google.in");
	String title=driver.getTitle();
	System.out.println(title);
	driver.close();
	
}
}
