package driverFactory;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunction.FunctionLibrary;
import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil {
	String inputpath ="./DataTables\\login.xlsx";
	String outputpath ="./DataTables/DataDrivenResults.xlsx";
	String TCSheet ="loginUser";
	ExtentReports report;
	ExtentTest logger;
	@Test
	public void startTest() throws Throwable
	{
		//generate Extentreports into target folder\
		report = new ExtentReports("./target/ExtentReports/login.html");
		//create reference object for ExcelFileUtil class
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);
		//count no of rows in login sheet
		int rc = xl.rowCount(TCSheet);
		Reporter.log("No of rows are  "+rc,true);
		for(int i=1;i<=rc;i++)
		{
			//start test case here
			logger = report.startTest("Validate Login Test");
			logger.assignAuthor("Venkat");
			//read username and password cell from TCSheet
			String username = xl.getCellData(TCSheet, i, 0);
			String password = xl.getCellData(TCSheet, i, 1);
			logger.log(LogStatus.INFO,username+"======"+ password);
			//call adminlogin method from functionlibaray class
			boolean res = FunctionLibrary.adminLogin(username, password);
			if(res)
			{
				//if res is true write as pass into status cell
				xl.setCelldata(TCSheet, i, 2, "Pass", outputpath);
				logger.log(LogStatus.PASS, "Valid username and password");
			}
			else
			{
				//store screen shot into one varibale
				File screen =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(screen, new File("./target/Sceenshot/"+i+"  "+"loginpage.png"));
				//if res is false write as Fail into status cell
				xl.setCelldata(TCSheet, i, 2, "fail", outputpath);
				logger.log(LogStatus.FAIL, "Invalid Username and password");
				
				
			}
			report.endTest(logger);
			report.flush(); 
			
		}
		
		
	}

}
