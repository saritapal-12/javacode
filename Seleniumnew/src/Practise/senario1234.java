package Practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class senario1234 {

	public static void main(String[] args) throws InterruptedException {
		//senario1();	
		senario2();
		//senario3();
	}
	public static void senario1() {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");
		driver.manage().window().maximize();

		WebElement frame1=driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frame1);

		WebElement frame2=driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(frame2);

		WebElement display=driver.findElement(By.xpath("//h1[text()='This page is displayed in an iframe']"));	

		System.out.println("text heading"+display.getText());
	}
	public static void senario2() throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");
		driver.manage().window().maximize();

		WebElement frame1=driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frame1);

		WebElement frame2=driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(frame2);

		Thread.sleep(3000);
		WebElement parentText = driver.findElement(By.xpath("//a[@href='/html/html_iframe.asp']"));
		String Print=parentText.getText();
		System.out.println("Parent text : "+Print);

		driver.quit();
	}
	public static void senario3() {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");

		WebElement frame1=driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frame1);

		WebElement frame2=driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(frame2);

		WebElement ChildText = driver.findElement(By.xpath("//h1[text()='This page is displayed in an iframe']"));
		System.out.println("Child iframe text : "+ChildText.getText());




	}
}



