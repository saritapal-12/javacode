package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class senariopractice3 {

	public static void main(String[] args) {
ChromeDriver driver =new ChromeDriver();
driver.get("http://localhost:8888");
WebElement wename=driver.findElement(By.name("user_name"));
wename.sendKeys("admin");

WebElement wepswd=driver.findElement(By.name("user_password"));
wepswd.sendKeys("admin");

WebElement welogin=driver.findElement(By.id("submitButton"));
welogin.click();


By weleads=By.xpath("");
WebElement leads=driver.findElement(weleads);
leads.click();

By weplus=By.xpath("");
WebElement plush=driver.findElement(weplus);
plush.click();

WebElement wename1=driver.findElement(By.name(""));
wename1.sendKeys("sarita");

WebElement welastname=driver.findElement(By.name(""));
welastname.sendKeys("pal");
Dimension dim=welastname.getSize();
int ht=dim.height;
int wt=dim.width;
System.out.println(ht);
System.out.println(wt);

By company=By.name("");
WebElement wecompany=driver.findElement(company);
wecompany.sendKeys("ABC PVT LTD");
wecompany.clear();
wecompany.sendKeys("XYZ PVT LTD");









	}

}
