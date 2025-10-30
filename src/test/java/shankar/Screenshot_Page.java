package shankar;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_Page {
	WebDriver driver;
	public Screenshot_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void screenshott() throws IOException

	{
		WebElement l = driver.findElement(By.xpath("/html/body/div[2]/main/section[1]/div/div/div[1]/div/a[2]"));
		System.out.println(l.getText());
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File(".//Screenshot//shan.png"));
	

	}
	public void scrn() throws IOException
	{
		driver.findElement(By.xpath("/html/body/div[2]/header/div[1]/div/div/ul/li/a")).click();
		driver.findElement(By.xpath("//*[@id=\"menu-item-207\"]/a")).click();
		WebElement li=driver.findElement(By.xpath("//*[@id=\"account_first_name\"]"));
		System.out.println(li.getText());
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File(".//Screenshot//shankar.png"));
	}
	
	
	
	
		
	



}
