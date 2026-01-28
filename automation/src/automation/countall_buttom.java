package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class countall_buttom {

	public static void main(String[] args) {
		printAlllinks();
		
		
		
	}
	public static void printAlllinks() {
		ChromeDriver driver =new ChromeDriver();
		driver.get("http://localhost:8888");
		
	By byusername=By.xpath("//input[@name='user_name']");
	WebElement weusername=driver.findElement(byusername);
	String attributeval =weusername.getAttribute("name");
	System.out.println("attributeval-------:"+attributeval);
	weusername.sendKeys("admin");
	
	By bypassword=By.xpath("//input[@name='user_password']");
	WebElement wepassword=driver.findElement(bypassword);
	String attributaval=wepassword.getAttribute("type");
	System.out.println("attributaval-----:"+attributaval);
	wepassword.sendKeys("admin");
	
	By bylogin=By.xpath("//input[@id='submitButton']");
	WebElement welogin=driver.findElement(bylogin);
welogin.click();

List<WebElement> links=driver.findElements(By.xpath("//a"));
for(int k=0; k<links.size();k++) {
	WebElement textoflinks=links.get(k);
	String alltextonpage=textoflinks.getText();
	
	
}
	}

	

}
