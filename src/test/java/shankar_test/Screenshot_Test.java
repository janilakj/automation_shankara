package shankar_test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import shankar.Screenshot_Page;

public class Screenshot_Test {
	WebDriver driver;
	@BeforeTest
	public void set()
	{
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		driver.get("https://www.shankarpharmacy.com/?srsltid=AfmBOopfG3M4U3Ggf213FgCW8J1xHTEDdZ6pAftzsFdErrEP3buXaj3G");
		driver.manage().window().maximize();
	}
   @Test
   public void test() throws IOException
   {
	   Screenshot_Page obj=new Screenshot_Page(driver);
	   obj.screenshott();
	   
	   
   }
   

}
