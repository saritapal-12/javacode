package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class senariopractice {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");
		driver.manage().window().maximize();
		By first=By.name("user_name");
		WebElement wefirst=driver.findElement(first);
		wefirst.sendKeys("Sarita");
		wefirst.clear();
		wefirst.sendKeys("admin");

		By pswd=By.name("user_password");
		WebElement wepswd=driver.findElement(pswd);
		wepswd.sendKeys("punam");
		String name=wepswd.getAttribute("value");
		System.out.println("invalid user name..."+name);
		wepswd.clear();
		wepswd.sendKeys("admin");
		wepswd.getAttribute("value");

		By login =By.id("submitButton");
		WebElement uslogin=driver.findElement(login);
		uslogin.click();

		//senerio second

		By search=By.name("query_string");
		WebElement search1=driver.findElement(search);
		search1.sendKeys("Contact1");
		String name1=search1.getAttribute("value");
		System.out.println(name1);
		search1.clear();
		search1.sendKeys("lead1");
		String name2=search1.getAttribute("value");
		System.out.println(name2);






	}

}
