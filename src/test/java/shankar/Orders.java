package shankar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Orders {
	WebDriver driver;
	By lemail=By.id("username");
	By lpswd=By.id("password");
	By llogin=By.name("login");
	public void setvalues(String email,String pswd)
	{
		
		driver.findElement(lemail).sendKeys(email);
		driver.findElement(lpswd).sendKeys(pswd);
	
	}
	public Orders(WebDriver driver)
	{
		this.driver=driver;
	}
	public void reg ()
	{
		driver.findElement(llogin).click();
	}
	public void order()
	{
		driver.findElement(By.xpath("//*[@id=\"post-164\"]/div/nav/ul/li[2]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"post-164\"]/div/div/div[2]/a")).click();
	    driver.findElement(By.xpath("//*[@id=\"main\"]/ul/li[5]/a[1]/picture/img")).click();
	    driver.findElement(By.xpath("//*[@id=\"Layer_1\"]")).click();
	    driver.findElement(By.xpath("//*[@id=\"yith-wcwl-icon-heart-outline\"]")).click();
	    driver.findElement(By.xpath("//*[@id=\"product-238\"]/div[2]/form/button")).click();
	    driver.findElement(By.xpath("/html/body/div[4]/div/div/div[4]/div[2]/a[2]")).click();
	    driver.findElement(By.xpath("//*[@id=\"product-238\"]/div[2]/form/a")).click();
	    driver.findElement(By.xpath("/html/body/div[4]/div/div/div[4]/div[2]/a[2]")).click();
	    driver.findElement(By.xpath("//*[@id=\"post-162\"]/div/div[2]/div/div/a")).click();
	    
	    
	    
	    
	    driver.findElement(By.xpath("//*[@id=\"billing_first_name\"]")).sendKeys("janila");
	    driver.findElement(By.xpath("//*[@id=\"billing_last_name\"]")).sendKeys("k j");
	    driver.findElement(By.xpath("//*[@id=\"billing_address_1\"]")).sendKeys("we55,kochi");
	    driver.findElement(By.xpath("//*[@id=\"billing_city\"]")).sendKeys("ernakulam");
	    driver.findElement(By.xpath("//*[@id=\"select2-billing_state-container\"] "));
	     driver.findElement(By.xpath("//*[@id=\"billing_state_field\"]/span/span/span[1]/span/span[2]/b"));
		 
		
		 
		 
		 driver.findElement(By.xpath("//*[@id=\"billing_postcode\"]")).sendKeys("679501");
		 driver.findElement(By.xpath("//*[@id=\"billing_phone\"]")).sendKeys("9567308324");
	     driver.findElement(By.xpath("//*[@id=\"place_order\"]")).click();
	    
	    
	    
	}
	
}
