package automation;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class verifytitle {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http:localhost:8888");
		String expectedtitle="Vtiger CRM5-commerial open source CRM";
		String actualtitle=driver.getTitle();
		System.out.println(expectedtitle);
		if(actualtitle.equals(actualtitle)) {
			System.out.println("actualtitle and expectedtitle are matched"+"title passed");

		}else {

			System.out.println("actualtitle are expectedtitle are not matched"+"title failed");
		}
		By username=By.xpath("//input[@name='user_name']");
		WebElement weusername=driver.findElement(username);
		if(weusername.isDisplayed()) {
			System.out.println("input box is visible");
		}
		else {
			System.out.println("input box is invisible");}
		if(weusername.isEnabled()) {
			System.out.println("input box is enable");
		}else {
			System.out.println("input box is dissble");
		}
		String wevalue =weusername.getAttribute("value");
		System.out.println(wevalue+"value of input box");

		if(wevalue.equals("")) {
			System.out.println("input box is blank");

		}else {
			System.out.println("input box is not blank");

		}
		WebElement Webusername=driver.findElement(By.name("user_name"));
		weusername.sendKeys("admin");
		String enteredvalue=Webusername.getAttribute("value");
		if(enteredvalue.equals("admin")) {
			System.out.println("pass: the username is visible");
		}else {
			System.out.println("fail: the username is unvisible");

		}
		By uspswd=By.xpath("//input[@name='user_password']");
		WebElement weuserpswd=driver.findElement(uspswd);
		if(weuserpswd.isDisplayed()) {
			System.out.println("password box is visible");
		}else {

		}
		System.out.println("password box is not visible");

		if(weuserpswd.isEnabled()) {
			System.out.println("password is enable");
		}else {

			System.out.println("password is not enable");
		}

		if(weuserpswd.equals("")) {
			System.out.println("input box is blank");
		}else {
			System.out.println("input box is not blank");
		}
		WebElement wepswd=driver.findElement(By.name("user_password"));
		String enteedvalue=wepswd.getAttribute("type");
		if(enteedvalue.equals("enteedvalue")) {
			System.out.println("pasword input box is mark--passed");
		}else {
			System.out.println("pasword input box is  not mark--failed");
		}
		wepswd.sendKeys("admin");

		By bylogin=By.xpath("//input[@id='submitButton']");
		WebElement welogin=driver.findElement(bylogin);
		if(welogin.isDisplayed()) {
			System.out.println("input box is visible");
		}else {
			System.out.println("input box is not visible");
		}
		if(welogin.isEnabled()) {
			System.out.println("login is enable");
		}
		else {
			System.out.println("login is not enable");
		}
		String actualhomepage=driver.getTitle();
		System.out.println("actualhomepage");
		String expectedhomepagetitle="Vtiger CRM5-commerial open source CRM";
		if(actualhomepage.equalsIgnoreCase(expectedhomepagetitle)) {
			System.out.println("home pagetitle should be match ----passed");
		}else {
			System.out.println("home pagetitle should be not match -----failed");
		}
		welogin.click();

		By leads=By.xpath("//a[@href=\"index.php?module=Leads&action=index\"]");
		WebElement weleads=driver.findElement(leads);
		if(weleads.isDisplayed()) {
			System.out.println("lead is display----passed");
		}else {
			System.out.println("lead is not display----failed");
		}
		if(weleads.isEnabled()) {
			System.out.println("lead is enable----password");
		}else {
			System.out.println("lead is not enable-----failed");
		}
		weleads.click();
		//
		//		By laedno=By.xpath("//select[@name='search_field']");                                                                                                                                                                                 
		//		WebElement welend= driver.findElement(laedno);
		//		Select Selobj = new Select(welend);
		//		WebElement selecttext= Selobj.getFirstSelectedOption();
		//		String  actualselecttext=selecttext.getText();
		//		String expectedselecttext="Lead No";
		//		if(actualselecttext.equals(expectedselecttext)) {
		//			System.out.println("actual and expected lead no is match ------passed "+expectedselecttext);
		//		}else{
		//			System.out.println("actual and expected lead no not is match ------failed "+actualselecttext);

		By add =By.xpath("//img [@src='themes/softed/images/btnL3Add.gif']");
		WebElement weadd =driver.findElement(add);
		if(weadd.isDisplayed()) {
			System.out.println("add is display----passed");
		}else {
			System.out.println("add is not display---failed");	}if(weadd.isEnabled()) {
			}
			if (weadd.isEnabled()) {
				System.out.println("add is enable----passed");
			}
			else{
				System.out.println("add is not enable----failed");
			}
			weadd.click();

			By first_name=By.xpath("//input[@name='firstname']");
			WebElement wefirst_name=driver.findElement(first_name);

			if(wefirst_name.isDisplayed()) {
				System.out.println("first name is visible----passed");
			}else{
				System.out.println("first name is not invisible---failed");
			}if(wefirst_name.isEnabled()) {
				System.out.println("first is not enable---passed");
			}else{
				System.out.println("first is not enable---passed");

			}
			String actualname =wefirst_name.getAttribute("value");
			System.out.println(actualname+"actualname is show the inputbox");
			if(actualname.equals("")) {
				System.out.println("first name is blank");
			}
			By first_value=By.xpath("//input[@name='firstname']");
			WebElement wefirst_value=driver.findElement(first_value);
			wefirst_value.sendKeys("sarita");
			String enter_first_value=wefirst_value.getAttribute("value");
			if(enter_first_value.equals("sarita")){
				System.out.println("pass the first name");
			}else {
				System.out.println("fail the first name");
			}
			By last_name =By.xpath("//input[@name='lastname']");
			WebElement welast_name=driver.findElement(last_name);

			if(welast_name.isDisplayed()) {
				System.out.println("last name is visible----passed");
			}else {
				System.out.println("last name is not invisible----failed");
			}if(welast_name.isEnabled()) {
				System.out.println("first is enable----passed");
			}else {
				System.out.println("first is not enable----failed");
			}
			String actualvalname =welast_name.getAttribute("value");
			System.out.println(actualname+"actualname is show the inputbox");
			if(actualname.equals("")) {
				System.out.println("last name is blank------passed");
			}else {
				System.out.println("last name is not ------failed");

			}
			By lastname=By.xpath("//input[@name='lastname']");	
			WebElement bylastname=driver.findElement(lastname);
			if(bylastname.isDisplayed()) {
				System.out.println("last input box is displayed-----passed ");
			}else{
				System.out.println("last input box is not displayed-----passed ");
			}
			if(bylastname.isEnabled()) {
				System.out.println("last input box is displayed-----passed ");
			}else{
				System.out.println("last input box is not displayed-----passed ");

			}
			String actuallastnameblank=bylastname.getAttribute("value");
			String expectedlastnameblank="";

			if(actuallastnameblank.equalsIgnoreCase(expectedlastnameblank)) {
				System.out.println("it should be lastname blank----passed");
			}else{
				System.out.println("it should be lastname blank----failed");
			}
			bylastname.sendKeys("pal");
			String actuallastvalue=bylastname.getAttribute("value");
			String expectedlastnamevalue="pal";
			if(actualname.equalsIgnoreCase(expectedlastnamevalue)){
				System.out.println("actual and expected last name is matched-----passed");
			}else{
				System.out.println("actual and expected last name is not matched-----failed");

				By companyname =By.xpath("//input[@name='company']");
				WebElement wecompany_name=driver.findElement(companyname);
				if( wecompany_name.isDisplayed()) {
					System.out.println("company name is------passed");

				}else {
					System.out.println("company name is not ------failed");
				}
				if(wecompany_name.isEnabled()) {
					System.out.println("company input box is enable---- passed");
				}else{
					System.out.println("company input box is not enable------ failed");
				}
				String actualcompanyblank=bylastname.getAttribute("value");
				String expectedcompanyblank="";
				if(actualcompanyblank.equalsIgnoreCase(expectedcompanyblank)) {
					System.out.println("should be company blank---passed");
				}else{
					System.out.println("should be company not blank---failed");
					wecompany_name.sendKeys("realme");
					String actualcompanyvalue=wecompany_name.getAttribute("value");
					String expectedcompanyvalue="realme";
					if(actualcompanyvalue.equalsIgnoreCase(expectedcompanyvalue)) {
					System.out.println("actual and expected company name is matched------passed");
				}else{
					System.out.println("actual and expected company name is not matched------failed");
				}	
				By titlename =By.xpath("//input[@id='designation']");
				WebElement bytitle=driver.findElement(titlename);
				if(bytitle.isDisplayed()) {
					System.out.println("title input box is displayed-----passed ");
				}else{
					System.out.println("title input box is not displayed-----failed");
				}	
				if(bytitle.isEnabled()) {
					System.out.println("title input box is not enable -----passed");
				}else{
					System.out.println("title input box isenable--------failed");
				}
				String actualtitlenameblank=bytitle.getAttribute("value");
				String expectedtitlenameblank="";
				if(actualtitlenameblank.equalsIgnoreCase(expectedtitlenameblank)) {
					System.out.println("it should be title blank ---------passed");
				}else{
					System.out.println("it should be not title blank-----failed  ");
				}
				bytitle.sendKeys("Ms");
				String actualtitlevalue=wecompany_name.getAttribute("value");
				String expectedtitlevalue="Ms";
				if(actualcompanyvalue.equalsIgnoreCase(expectedcompanyvalue)) {
				System.out.println("actual and expected title name is matched------passed");
			}else{
				System.out.println("actual and expected title name is not matched------failed");
				}
				By leadsourceddropdown=By.xpath("//select[@name='leadsource']");
				WebElement byleadsourceddropdown=driver.findElement(leadsourceddropdown);
				
				if(byleadsourceddropdown.isDisplayed()) {
					System.out.println(" leadsourceddropdown input box is displayed------passed");
				}else{
					System.out.println(" leadsourceddropdown input box is not displayed------failed");
				}
				if(byleadsourceddropdown.isEnabled()) {
				System.out.println("leadsourceddropdown input box is enable-----passed");
				}else{
					System.out.println("leadsourceddropdown input box is not enable-----failed");
				}

				String actualleadsourcedblank=bytitle.getAttribute("value");
				String expectedleadsourcedblank ="";
				if(actualleadsourcedblank.equalsIgnoreCase(actualleadsourcedblank)) {
					System.out.println("it should be leadsource blank ---------passed");
				}else{
					System.out.println("it should be not leadsource blank-----failed  ");
				}
				byleadsourceddropdown.sendKeys("patner");
				String  leadsource=wecompany_name.getAttribute("value");
				String  expectedleadsourced="patner";
				if( expectedleadsourced.equalsIgnoreCase( expectedleadsourced)) {
				System.out.println("actual and expected lead name is matched------passed");
			   }else{
				System.out.println("actual and expected lead name is not matched------failed");
				}
				
				By industy=By.xpath("//select[@name='industry']");
				WebElement byindusty=driver.findElement(industy);
				if(byindusty.isDisplayed()) {
				System.out.println("industy input box is dispalyed-----passed");
				}else{
				System.out.println("industy input box is not dispalyed-----failed");
				}
				if(byindusty.isEnabled()) {
					System.out.println("industy input box is enable-----passed");
				}else{
					System.out.println("industy input box is not enable-----failed");
					
				}
				String actualindusty=bytitle.getAttribute("value");
				String expectedindusty="";
				if(actualindusty.equalsIgnoreCase(actualindusty)) {
					System.out.println("it should be industy blank ---------passed");
				}else{
					System.out.println("it should be not industy blank-----failed  ");
				}
				byindusty.sendKeys("biotecnology");
				String bindusty=byindusty.getAttribute("value");
				String  expectedindustyvalu="biotecnology";
				if( expectedindusty.equalsIgnoreCase( expectedleadsourced)) {
				System.out.println("actual and expected industy name is matched------passed");
			   }else{
				System.out.println("actual and expected industyname is not matched------failed");
			   }
				By anunalrevenue=By.xpath("//input[@name='annualrevenue']");
				WebElement byanunalrevenue=driver.findElement(anunalrevenue);
				if(byanunalrevenue.isDisplayed()) {
					System.out.println("anunalrevenue input box is displayed----passed");
				}else{
					System.out.println("anunalrevenue input box is not displayed----failed");
				}
				if(byanunalrevenue.isEnabled()) {
					System.out.println("anunalrevenue input box is enable----passed");
				}else{
					System.out.println("anunalrevenue input box is not enable----failed");
				}
					String actualannualrevenue=byanunalrevenue.getAttribute("value");
					String expectedannualrevenue="";
					if(actualannualrevenue.equalsIgnoreCase(actualindusty)) {
						System.out.println("it should be annualrevenue blank ---------passed");
					}else{
						System.out.println("it should be not annualrevenue blank-----failed  ");
					}
				     byanunalrevenue.sendKeys("58");
					String actualbyannalrevenue=byanunalrevenue.getAttribute("value");
					String  expectedbyannulrevenue="58";
					if( expectedannualrevenue.equalsIgnoreCase( expectedleadsourced)) {
					System.out.println("actual and expected annualrevenue name is matched------passed");
				   }else{
					System.out.println("actual and expected annualrevenue name is not matched------failed");
				   }
				By noofemloyees=By.xpath("//input[@id='noofemployees']");
				WebElement byemployees=driver.findElement(noofemloyees);
				if(byemployees.isDisplayed()) {
					System.out.println("employees input box is display---passed");
				}else{
					System.out.println("employees input box is not display---failed");
				}
				if(byemployees.isEnabled()) {
					System.out.println("employees input box is enable-----passed");
				}else{
				System.out.println("employees input box is enable-----passed");
				}
				String actualemployee=byemployees.getAttribute("value");
				String expectedemployees="";
				if(actualemployee.equalsIgnoreCase(actualemployee)) {
					System.out.println("it should be employee blank ---------passed");
				}else{
					System.out.println("it should be not employee blank-----failed  ");
				}
				byemployees.sendKeys("70");
				String byemployee=byemployees.getAttribute("value");
				String  expectedemployee="70";
				if( expectedemployee.equalsIgnoreCase( expectedemployee)) {
				System.out.println("actual and expected employee name is matched------passed");
			   }else{
				System.out.println("actual and expected employee name is not matched------failed");
				}
				By secondryemail=By.xpath("//input[@id='secondaryemail']");	
				WebElement bysecondryemail=driver.findElement(secondryemail);
				if(bysecondryemail.isDisplayed()) {
					System.out.println("secondryemail input box is displayed-----passed");
				}else{
				System.out.println("secondryemail input box is not displayed-----passed");
				}
				if(bysecondryemail.isEnabled()) {
					System.out.println("secondryemail input is enable------passed");
				}else{
                System.out.println("secondryemail input is not enable------failed");
                }
				String actualsecondry=bysecondryemail.getAttribute("value");
				String expectedsecondryemail="";
				if(actualsecondry.equalsIgnoreCase(expectedsecondryemail)) {
					System.out.println("it should be secondryemail  blank ---------passed");
				}else{
					System.out.println("it should be not secondryemail blank-----failed  ");
				}
			     bysecondryemail.sendKeys("priyanka.pal@gmial.com");
				String actualsecondryemail=bysecondryemail.getAttribute("value");
				String  expectedbysecondryemail="priyanka.pal@gmial.com";
				if( expectedsecondryemail.equalsIgnoreCase( expectedleadsourced)) {
				System.out.println("actual and expected  secondryemail name is matched------passed");
			   }else{
				System.out.println("actual and expected secondryemail name is not matched------failed");
			   }
				}
				
				
				
				
				
				
				
				
				
				
				
				}	}	
	
	}	
	










































