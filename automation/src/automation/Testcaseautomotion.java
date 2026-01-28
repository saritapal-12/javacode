package automation;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcaseautomotion {

	public static void main(String[] args) {
		verifycreatelead();
		equalsmethod();
		
	}

	public static void verifycreatelead() {	

		ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");

		String expectedTitle="Vtiger CRM5-commerial open source CRM";
		String actualTitle= driver.getTitle();

		if(actualTitle.equals(expectedTitle)){
			System.out.println("actualTitle andexpectdTitle are matched---"+"passed");
		}else{System.out.println("actualTitle andexpectdTitle are not matched---"+"failed");


		WebElement expectedName=driver.findElement(By.xpath("//input[@name='user_name']"));
		}}

	public static void equalsmethod() {
		String name1="sarita";
		String name2="SARITA";
		if(name1.equals(name2)) {

			System.out.println("name1 and name2 are matched---"+"password");

		}else {
			System.out.println("name1 and name2 are not matched---"+"failed");
		}
	}
}









