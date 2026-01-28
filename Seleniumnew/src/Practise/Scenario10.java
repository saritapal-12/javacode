package Practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Scenario10 {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		Thread.sleep(2000);
		By leads=By.xpath("//a[@href='index.php?module=Leads&action=index']");
		WebElement bylead= driver.findElement(leads);
		bylead.click();
		
//Q1: Find how many lead records (rows) are displayed 
//on the Leads page table and print the total count.
		
List<WebElement>row=driver.findElements(By.xpath(""));

		

	
	
	}

}
