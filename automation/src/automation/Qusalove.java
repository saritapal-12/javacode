package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Qusalove {

	public static void main(String[] args) {
	
	ChromeDriver driver=new ChromeDriver();
	driver.get("http://localhost:8888");
	
	By username=By.xpath("//input[@name='user_name']");
	WebElement wename=driver.findElement(username);
	wename.sendKeys("admin");
	
	By userpassword=By.xpath("//input[@name='user_password']");
	WebElement wepassword=driver.findElement(userpassword);
	wepassword.sendKeys("admin");
	
	By bylogin=By.xpath("//input[@id='submitButton']");
	WebElement welogin=driver.findElement(bylogin);
	welogin.click();
	
	
	
	
	
	
	
	
	
		
		
		

		
		
		
		
		
		

	}

}
