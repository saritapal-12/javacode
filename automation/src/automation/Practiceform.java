package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practiceform {

	public static void main(String[] args) {
ChromeDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/automation-practice-form");

//Student Registration Form
    
   WebElement firstname= driver.findElement(By.xpath("//input[@id='firstName']"));
    firstname.sendKeys("sarita");
    
    driver.findElement(By.xpath("//label[@for='gender-radio-1']")).click();
    
    
    WebElement bymobnum=driver.findElement(By.xpath("//input[@id='userNumber']"));
    bymobnum.sendKeys("7905111804");
    
    WebElement submitbuttom=driver.findElement(By.xpath("//button[@id='submit']"));
    submitbuttom.click();
    
     

	}

}
