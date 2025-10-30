package shankar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Shankar_page {
	WebDriver driver;
	By lname=By.id("reg_username");
	By lemail=By.id("reg_email");
	By lpswd=By.id("reg_password");
	By lreg=By.name("register");
	
	
	
	
	
	public void setvalues(String name,String email,String pswd)
	{
		driver.findElement(lname).sendKeys(name);
		driver.findElement(lemail).sendKeys(email);
		driver.findElement(lpswd).sendKeys(pswd);
	
	}
	
	public void set()
	{
		driver=new ChromeDriver();
	}
	
	public void register()
	{
		driver.findElement(lreg).click();
	}
	public Shankar_page(WebDriver driver)
	{
		this.driver=driver;
	}
	

}

