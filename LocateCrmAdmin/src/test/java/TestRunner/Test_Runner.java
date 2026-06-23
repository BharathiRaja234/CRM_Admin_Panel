package TestRunner;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.Base_Class.Base_Class;

import io.cucumber.java.Before;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


	
	@RunWith(Cucumber.class)
	@CucumberOptions(features="C:\\Users\\HP\\eclipse-workspace\\LocateCrmAdmin\\src\\test\\java\\Features\\crmadmin.feature",
	dryRun = false,
	tags="@test",
	plugin= {"pretty","html:target/html/report.html"},
	glue="StepDefinition",monochrome = true)
	

	
	
	public class Test_Runner extends Base_Class {

		@BeforeClass
		public static void start() {
			driver = Base_Class.Browser_Launch();
			maximize();
		}
		
		@AfterClass
	  public static void close() {
		driver.close();
		}
	}
