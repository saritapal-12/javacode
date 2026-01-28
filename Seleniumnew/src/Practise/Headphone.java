package Practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Headphone {

	public static void main(String[] args) throws InterruptedException {
	
		//T_shirts();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		
	Thread.sleep(3000);
	
	WebElement headphone=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	 headphone.sendKeys("headphone");

	 driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
	 
	 Thread.sleep(2000);
	
	 List<WebElement> headphones= driver.findElements(By.xpath("//div[@class='a-row a-size-small']"));
	 for(int i=0;i<headphones.size();i++) {
		 WebElement All_headphones_print=headphones.get(i);
		 System.out.println("All_headphonesis  "+i+" "+All_headphones_print.getText());
		 
	 }
	}
	

public static void T_shirts() throws InterruptedException {
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.amazon.com/");

Thread.sleep(3000);

WebElement t_shirts=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
t_shirts.sendKeys("T_shirts");
	
	WebElement searchbar=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
	searchbar.click();
	
	List<WebElement> T_shirts = driver.findElements(By.xpath("//a"));
	for(int i=0;i<T_shirts.size();i++){
		WebElement all_T_shirts_print=T_shirts.get(i);
		System.out.println("all_T_shirts  "+i+" "+all_T_shirts_print.getText());
		
	}
	

}
}


	 
	 
	
	 
	 
	
	
	
	





