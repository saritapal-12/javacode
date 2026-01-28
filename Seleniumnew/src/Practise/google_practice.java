package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class google_practice {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		//WebElement google=driver.findElement(By.xpath("//a[text()='Gmail']"));
		// google.click();
		
	WebElement searchbox=driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
	searchbox.sendKeys("selenium");
	}

}
