package shankar_test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import shankar.Login;



public class Login_test {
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
	public void test1() throws IOException
	{
		
		Login obj=new Login(driver);
		obj.setvalues("janila14kj@gmail.com"," janila@123");
		obj.reg();
		obj.display();
		obj.scrn();
		obj.clickz();
		obj.scrolldwn1();
		obj.scrolldwn2();
		obj.scrolldwn3();
		obj.actual();
		obj.titleveri();
		
	}
}




