package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class xpath {

	private static final Actions objaction=null;
	
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http:localhost:8888");
		
	WebElement weusername=driver.findElement(By.name("user_name"));
	weusername.sendKeys("admin");
	
	WebElement wepassword=driver.findElement(By.name("user_password"));
	wepassword.sendKeys("admin");
		
	WebElement welogin=driver.findElement(By.id("submitButton"));
	welogin.click();
	
	WebElement welead=driver.findElement(By.xpath("//a[@href='index.php?module=Leads&action=index']"));
	welead.click();
	
	
	
	WebElement welush=driver.findElement(By.xpath(""));
	
	}

}
