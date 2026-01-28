package Practise;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scroll_page {

	public static void main(String[] args) throws InterruptedException {
		//IframElement();
		//java_script();
		// w4s2();
		 w4s3() ;
	}
	

    public static void IframElement() throws InterruptedException {
    	
    	ChromeDriver driver = new ChromeDriver();
    	driver.get("https://www.w3schools.com/");
  	driver.manage().window().maximize();
   	Actions act = new Actions(driver);
    	act.scrollByAmount(0, 12200).perform();
   	Thread.sleep(2000);
    	
   	WebElement frame1 = driver.findElement(By.xpath("//iframe[@title='How To Selection']"));
   	driver.switchTo().frame(0);
//    	
//    
    	WebElement clickButton = driver.findElement(By.xpath("//a[@class='next']"));
  	clickButton.click();
  	driver.switchTo().defaultContent();

   	driver.findElement(By.xpath("//a[text()='Learn How To']")).click();
   	    	 
    	}
public static void java_script() throws InterruptedException {
	ChromeDriver driver= new ChromeDriver();
	driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");
	Thread.sleep(2000);
	
	driver.manage().window().maximize();
	WebElement frame=driver.findElement(By.xpath("//iframe[@id='ifarameResult']"));
	Thread.sleep(2000);
	
	driver.switchTo().frame(frame);
	driver.findElement(By.xpath("//button[@type='button']")).click();
	
}
public static void w4s2() {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_iframe");
}
public static void w4s3() {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/iframe");
	WebElement crosclick=driver.findElement(By.xpath("//div[@class='tox-icon']"));
	crosclick.click();
}


}





	


