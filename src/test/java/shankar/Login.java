package shankar;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Login {
	WebDriver driver;
	By lemail=By.id("username");
	By lpswd=By.id("password");
	By llogin=By.name("login");
	public void set()
	{
		driver=new ChromeDriver();
	}
	public void setvalues(String email,String pswd)
	{
		driver.findElement(lemail).sendKeys(email);
		driver.findElement(lpswd).sendKeys(pswd);
	}
	public void reg ()
	{
		driver.findElement(llogin).click();
	}
	public Login(WebDriver driver)
	{
		this.driver=driver;
	}
  public void display()
  {
	  WebElement li = driver.findElement(By.xpath("//*[@id=\"menu-item-292\"]/a"));
		Actions act=new Actions(driver);
		act.moveToElement(li);
		act.perform();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"menu-item-60\"]/a")));
		driver.findElement(By.xpath("//*[@id=\"menu-item-60\"]/a ")).click();

  }
  public void scrn() throws IOException
	{
		
		WebElement lli=driver.findElement(By.xpath("/html/body/div[1]/main/section[1]/div/div/h2"));
		System.out.println(lli.getText());
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File(".//Screenshot//shankar.png"));
	}
  public void clickz()
  {
	  driver.findElement(By.xpath("//*[@id=\"menu-item-309\"]/a")).click();
	 WebElement j= driver.findElement(By.xpath("//*[@id=\"main\"]/form/select"));
	 Select a=new Select(j);
	 a.selectByIndex(2);
  }
  public void scrolldwn1()
  {
	  JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)"," ");
  }
  public void scrolldwn2()
  {
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  js.executeScript("arguments[0].scrollIntoView();",driver.findElement(By.xpath("//*[@id=\"main\"]/ul/li[14]/a[1]/picture/img")));
  
  
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"main\"]/ul/li[16]/a[1]/picture/img")));
  }
  public void scrolldwn3()
  {
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	  driver.findElement(By.xpath("/html/body/div[2]/footer/div/div/div[2]/div[3]/ul/li[3]/a")).click();
  }
  public void actual()
  {
  	String actualurl=driver.getCurrentUrl();
  	System.out.println(actualurl);
  	String expturl="https://www.shankarpharmacy.com/my-account/";
  	if(expturl.equals(actualurl))
  	{
  		System.out.println("login successful");
  		
  	}
  	else
  	{
  		System.out.println("login failed");
  	}

  }
  public void titleveri()
  {
	  
	
		String actualtitle=driver.getTitle();
	  	System.out.println(actualtitle);
	  	String expttitle="https://www.shankarpharmacy.com/my-account/";
	  	if(expttitle.equals(actualtitle))
	  	{
	  		System.out.println("title verified");
	  		
	  	}
	  	else
	  	{
	  		System.out.println("title not verified");
	  	}


  }
   
  }

  
	
		  
  


