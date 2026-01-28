package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class leadstableautomation {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
       driver.get("http://localhost:8888");
       
       List<WebElement>rows=driver.findElements(By.xpath("//table[@id='leadstable'//tr]"));
System.out.println("total number of leads:"+rows.size());
////////////////////////////////////////////////////////////////////////

List<WebElement>leadnames=driver.findElements(By.xpath("//table[@id='lardstable'])//tr/td[1"));
for(WebElement name:leadnames) {
System.out.print(name.getText());
////////////////////////////////////////////////////////////////////////////////////////////

List<WebElement>checkboxes=driver.findElements(By.xpath("//table[@id='leadtable']//input[@type='checkbox']"));
for(int i=0;i<3;i++) {
	checkboxes.get(i).click();
	
	///////////////////////////////////////////////////////////////////////////////////////////////////////////////

	List<WebElement>editbuttom=driver.findElements(By.xpath("//table[@id'leadstable']"));

}
		
}


	}

}
