package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumpractice {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.get("http://localhost:8888");

		By byusername =By.xpath("//input[@name='user_name']");
		WebElement weusername=driver.findElement(byusername);
		String attributeval=weusername.getAttribute("name");
		System.out.println("attibute---"+attributeval);
		weusername.sendKeys("admin");

		By byuspswd=By.xpath("//input[@name='user_password']");
		WebElement weuspswd=driver.findElement(byuspswd);
		String attributevalpswd=weuspswd.getAttribute("type");
		System.out.println("attributevalpswd---"+attributevalpswd);
		weuspswd.sendKeys("admin");

		By bylogin=By.xpath("//input[@id='submitButton']");
		WebElement welogin=driver.findElement(bylogin);
		String attributelogin=welogin.getAttribute("value");
		System.out.println("attributelogin---"+attributelogin);
		welogin.sendKeys("login");

	}




}















