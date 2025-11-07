package commonFunction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import utils.AppUtil;

public class FunctionLibrary extends AppUtil {
	//method for login
		public static boolean adminLogin(String user,String pass) throws Throwable
		{
			driver.get(conpro.getProperty("Url"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			WebElement username = driver.findElement(By.xpath(conpro.getProperty("Objuser")));
			username.clear();
			username.sendKeys(user);
			WebElement password = driver.findElement(By.xpath(conpro.getProperty("Objpass")));
			password.clear();
			password.sendKeys(pass);
			driver.findElement(By.xpath(conpro.getProperty("ObjLogin"))).click();
			Thread.sleep(4000);
			String Expected ="dashboard";
			String Actual = driver.getCurrentUrl();
			if(Actual.contains(Expected))
			{
				driver.findElement(By.xpath(conpro.getProperty("Objlogout"))).click();
				Thread.sleep(3000);
				Reporter.log("Login success",true);
				return true;
			}
			else
			{
				String errormessage = driver.findElement(By.xpath(conpro.getProperty("ObjAlertMessage"))).getText();
				Thread.sleep(3000);
				driver.findElement(By.xpath(conpro.getProperty("ObjOk"))).click();
				Thread.sleep(3000);
				Reporter.log(errormessage,true);
				return false;
			}
			
			
		}

}
