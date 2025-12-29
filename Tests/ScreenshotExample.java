package Tests;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ScreenshotExample {
	public static void main(String[] args) throws AWTException, IOException {
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
	WebDriver driver=new ChromeDriver(chromeoptions);
	driver.navigate().to("https://www.leafground.com/file.xhtml;jsessionid=node014y1mpt7kcf6l7bmqdbn2g5fm8689094.node0");
	/*TakesScreenshot screenshot=(TakesScreenshot) driver;
	File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
	File destinationFile=new File("C:\\Users\\user\\Desktop\\Divya\\sample.png");
	FileUtils.copyFile(sourceFile,destinationFile);*/
	
	
	
}
}