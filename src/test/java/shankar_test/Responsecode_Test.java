package shankar_test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import shankar.Responsecode_page;

public class Responsecode_Test {
	WebDriver driver;
	@BeforeTest
	public void set()
	{
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		driver.get("https://www.shankarpharmacy.com/?srsltid=AfmBOoqNj7oK_ehYDrV3byLCgb-HT5RI2242Jnm5MmUwx8aKUkwFCR1y");
		driver.manage().window().maximize();
	}
	@Test
	public void test1() throws Exception
	{
		Responsecode_page obj=new Responsecode_page(driver);
		obj.test();
		
	}

}
