package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon_practice {

	public static void main(String[] args) throws InterruptedException {
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.amazon.com/");
Thread.sleep(2000);
WebElement moallpro=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
moallpro.sendKeys("phone");
driver.findElement(By.xpath(""));





 }
 
 
 
 
 
 
 
 
// seachclick=driver.findElement(By.xpath("//input[@type='submit']"));
//seachclick.click();
//
//List<WebElement>all_mobile=driver.findElements(By.xpath("//h2[@class='a-size-midium a-spacing-none a-color-base a-text-normal']"));
//int totalmobile=all_mobile.size();WebElement
//System.out.println(totalmobile);
//	}
	}

