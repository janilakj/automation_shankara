package shankar;

import java.net.HttpURLConnection;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Responsecode_page {
	WebDriver driver;
	public void test() throws Exception
	{
		URL ob=new URL("https://www.shankarpharmacy.com/my-account/");
		HttpURLConnection con=(HttpURLConnection)ob.openConnection();
		con.connect();
		if(con.getResponseCode()==200)
		{
			System.out.println("link valid");
			
		}
		else if(con.getResponseCode()==404)
		{
			System.out.println("broken link");
			
			
		}
		else
		{
			System.out.println("other response code");
			
			
		}
			
	}
	public Responsecode_page(WebDriver driver)
	{
		this.driver=driver;
	}
	 
	



}
