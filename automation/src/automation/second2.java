package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class second2 {

	
private static WebElement username;

public static void main(String[] args) {
		
	ChromeDriver driver=new ChromeDriver();	
	driver.get("http://instagram");
	WebElement usrename=driver.findElement(By.name("user name"));	
	username.sendKeys("admin");	
	WebElement userpaswd=driver.findElement(By.name("userpaswd"));
	userpaswd.sendKeys("admin");
	WebElement uslogin=driver.findElement(By.id("submiButtom"));
	uslogin.click();
	
		
		
		
		
		

	}

}
