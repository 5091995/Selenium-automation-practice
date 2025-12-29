package Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class UpLoadDownloadExamples {

	public static void main(String[] args) throws AWTException {
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
	WebDriver driver=new ChromeDriver(chromeoptions);
	driver.navigate().to("https://www.leafground.com/file.xhtml;jsessionid=node014y1mpt7kcf6l7bmqdbn2g5fm8689094.node0");
	TakesScreenshot screenshot=(TakesScreenshot) driver;
	File sourceFile=
	//WebElement file1=driver.findElement(By.xpath("//h5[text()='Basic Upload']/following::span[text()='Choose'][1]"));
	//file1.click();
	
	WebElement download=driver.findElement(By.xpath("//span[text()='Download']"));
	download.click();
	File fileLocation=new File("C:\\Users\\user\\Downloads");
	File[] totalFiles=fileLocation.listFiles();
	for (File file : totalFiles) {
		if(file.getName().equals("Testleaf Logo.png"))
		{
			System.out.println("File is downloaded");
			break;
		}
	}
	
	WebElement file2=driver.findElement(By.xpath("//h5[text()='Basic Upload']/following::span[text()='Choose'][2]"));
	file2.click();
	
	String file="C:\\Users\\user\\Downloads\\Testleaf Logo.png";
	StringSelection selection=new StringSelection(file);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);
	Robot robot=new Robot();
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_V);
	robot.keyRelease(KeyEvent.VK_CONTROL);
	robot.keyRelease(KeyEvent.VK_V);
	robot.keyPress(KeyEvent.VK_ENTER);
	robot.keyRelease(KeyEvent.VK_ENTER);
	
	}

}
