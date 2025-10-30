package shankar_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import shankar.Shankar_page;

public class Shankar_test {
	WebDriver driver;
	@BeforeTest
	public void set()
	{
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		driver.get("https://www.shankarpharmacy.com/my-account/");
		driver.manage().window().maximize();
	}
	@Test
	public void test1()
	{
		Shankar_page obj=new Shankar_page(driver);
	    obj.setvalues("Janila14","janila14kj@gmail.com", "janila@123");
	    obj.register();
	    
	}

}
