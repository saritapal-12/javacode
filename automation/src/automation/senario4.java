package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class senario4 {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");

		String gettitle=driver.getTitle();
		System.out.println("Found of titile is vtiger---"+gettitle);   

		String bypagesource=driver.getPageSource();
		System.out.println(bypagesource);

		String getcurrenturl=driver.getCurrentUrl();
		System.out.println("current is vtigerweb base application----"+getcurrenturl);

		WebElement weusername=driver.findElement(By.xpath("//input[@type='text']"));
		weusername.sendKeys("admin");
		weusername.clear();
		String attributevalweusername=weusername.getAttribute("name");
        System.out.println("first clear in the inputbox than enter the current name"+attributevalweusername);
	
	
	
	}

}
