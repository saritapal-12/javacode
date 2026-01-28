package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class myaction {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888/");
		

WebElement webusername=driver.findElement(By.xpath("//input[@name='user_name']"));
webusername.sendKeys("admin");

WebElement webpassword=driver.findElement(By.xpath("//input[@name='user_password']"));
webpassword.sendKeys("admin");

WebElement welogin=driver.findElement(By.xpath("//input[@id='submitButton']"));
welogin.click();

WebElement welead=driver.findElement(By.xpath("//a[@href='index.php?module=Leads&action=index']"));
welead.click();

WebElement weplush=driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']"));
weplush.click();

WebElement moreclick=driver.findElement(By.xpath("//a[@href='javascript:;']"));
Actions Objaction=new Actions(driver);
Objaction.moveToElement(moreclick).build().perform();

WebElement administrator=driver.findElement(By.xpath("img[src='themes/softed/images/user.PNG']"));
Actions ActObj=new Actions(driver);
ActObj.moveToElement(administrator).build().perform();























		
		
		
		
		
		
		
	}
}