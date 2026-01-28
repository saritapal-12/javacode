package Practise;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Aleart_Heading {

	public static void main(String[] args) {
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--start-maximized");
		
		
ChromeDriver driver=new ChromeDriver(option);
driver.get("https://demo.guru99.com/test/delete_customer.php");
driver.findElement(By.xpath("//input[@type='text']")).sendKeys("12345");
driver.findElement(By.xpath("//input[@name='submit']")).click();
Alert alert = driver.switchTo().alert();
String text =alert.getText();		
System.out.println( "first text print  " +text);	
alert.accept();





	}

}
