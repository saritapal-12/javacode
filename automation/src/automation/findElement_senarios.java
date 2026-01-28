package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class findElement_senarios {

	public static void main(String[] args) {
		
		
	ChromeDriver driver=new ChromeDriver();
    Actions actobj=new Actions(driver);

	driver.get("http://localhost:8888");
	WebElement weUsername=driver.findElement(By.xpath("//input[@name='user_name']"));
	weUsername.sendKeys("admin");
	WebElement wepasswordname=driver.findElement(By.xpath("//input[@name='user_password']"));
    wepasswordname.sendKeys("admin");
    WebElement welogin=driver.findElement(By.xpath("//input[@id='submitButton']"));
    welogin.click();
    List<WebElement> listmodulelinks=driver.findElements(By.xpath("//td[@class='tabUnSelected']"));
	
	 for(int i=0;i<listmodulelinks.size();i++)
	 {
		WebElement text= listmodulelinks.get(i);
		String str=text.getText();
		System.out.println("get text:"+str);
	 }
	
	
	}
	
	
	
}
