package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice2{
	
public static void main (String[]args) {
ChromeDriver driver=new ChromeDriver();
driver.get("http://localhost:8888");
driver.manage().window().maximize();
By user=By.name("user_name");
WebElement weusername=driver.findElement(user);
weusername.sendKeys("admin");

By password =By.name("user_password");
WebElement wepsw=driver.findElement(password);
wepsw.sendKeys("admin");

By login =By.id("submitButton");
WebElement weuser=driver.findElement(login);
weuser.click();

By byleads=By.xpath("//a[@href='index.php?module=Leads&action=index']");
WebElement weleads=driver.findElement(byleads);
weleads.click();

By plush=By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']");
WebElement weplush=driver.findElement(plush);
weplush.click();

By first=By.name("firstname");
WebElement wefirst=driver.findElement(first);
wefirst.sendKeys("priya");
wefirst.clear();
wefirst.sendKeys("sarita");

String value =wefirst.getAttribute("value");
System.out.println("entered lead first name------"+value);

By lastname=By.name("lastname");
WebElement welast=driver.findElement(lastname);
welast.sendKeys("yadav");
welast.clear();
welast.sendKeys("Pal");

By companyname=By.name("company");
WebElement wecompany=driver.findElement(companyname);
wecompany.sendKeys("macho");
wecompany.clear();
wecompany.sendKeys("lux");

By titlename=By.name("designation");
WebElement wetitle=driver.findElement(titlename);
wetitle.sendKeys("relaince");
wetitle.clear();
wetitle.sendKeys("relainced");

By byind=By.name("leadsource");
WebElement weind=driver.findElement(byind);
weind.sendKeys("Employee");

By byinds=By.name("industry");
WebElement weinds=driver.findElement(byinds);
weinds.sendKeys("education");

By annual=By.name("annualrevenue");
WebElement  wenual =driver.findElement(annual);
wenual.sendKeys("500");

 By bynoofemployee=By.id("noofemployees");
WebElement wenoofemloyee=driver.findElement(bynoofemployee);
wenoofemloyee.sendKeys("100");

By bysecondaryeemail=By.id("secondaryemail");
WebElement secondaryemail=driver.findElement(bysecondaryeemail);
secondaryemail.sendKeys("priya1234@gamil.com");

By byphone=By.id("phone");
WebElement phone=driver.findElement(byphone);
phone.sendKeys("1234567890");

By bymobile=By.id("mobile");
WebElement wemobile=driver.findElement(bymobile);
wemobile.sendKeys("7905111804");

By byfax=By.id("fax");
WebElement wefax=driver.findElement(byfax);
wefax.sendKeys("73184653");

By byemail=By.id("email");
WebElement weemail=driver.findElement(byemail);
weemail.sendKeys("sarita123@gmail.com");

By web=By.name("website");
WebElement ueweb=driver.findElement(web);
ueweb.sendKeys("Vtiger");

By byleadstatus=By.name("leadstatus");
WebElement weleadstatus=driver.findElement(byleadstatus);
weleadstatus.sendKeys("Hot");

By byrating=By.name("rating");
WebElement werating=driver.findElement(byrating);
werating.sendKeys("Active");

By byuser=By.xpath("//input[@type='radio']");
WebElement weuse1=driver.findElement(byuser);
weuse1.click();

By bypostbox=By.id("pobox");
WebElement wepostbox=driver.findElement(bypostbox);
wepostbox.sendKeys("mondh");

By bycity=By.id("city");
WebElement wecity=driver.findElement(bycity);
wecity.sendKeys("bhadohi");

By bystate=By.id("state");
WebElement westate=driver.findElement(bystate);
westate .sendKeys("up");

By bystreet=By.name("lane");
WebElement westreet=driver.findElement(bystreet);
westreet.sendKeys("barmohani");

By bypostalcode=By.id("code");
WebElement weposttalcode=driver.findElement(bypostalcode);
weposttalcode.sendKeys("221406");

By bycountry=By.id("country");
WebElement wecountry=driver.findElement(bycountry);
wecountry.sendKeys("india");

By bydescription=By.name("description");
WebElement bydescription1=driver.findElement(bydescription);
bydescription1.sendKeys("this is good application");

//By bysave=By.name("button");
//WebElement wesave=driver.findElement(bysave);
//wesave.click();

}
}


