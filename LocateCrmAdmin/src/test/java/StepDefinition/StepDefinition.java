package StepDefinition;



import static org.junit.Assert.assertEquals;

import java.io.IOException;

import com.Base_Class.Base_Class;
import com.Pom_Class.Pom_Class;

import Helper_Package.File_reader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends Base_Class{
	
	Pom_Class pm=new Pom_Class(driver);
	//valid credential
	@Given("user launches the application")
	public void user_launches_the_application() throws IOException {
		String url = File_reader.getInstance().getInstanceAR().url();
		driver.get( url);
	}
	
	@Given("user enters the {string} in the email field")
	public void user_enters_the_in_the_email_field(String string) {
		click(pm.getEmailbtn());
		sendkeys(pm.getEmailbtn(), string);
	   
	}
	@Given("user enters the {string} in the password field")
	public void user_enters_the_in_the_password_field(String string) {
		sendkeys(pm.getPassswordbtn(), string);
	  
	}
	@When("user clicks the login button")
	public void user_clicks_the_login_button() throws InterruptedException {
	   click(pm.getLoginbtn());
	  
	}
	@Then("user should be on dashboard")
	public void user_should_be_on_dashboard() {
		String expect="Admin Dashboard";
		String act = pm.getDashboard().getText();
		assertEquals(expect, act);
	  System.out.println(act);
	}
	//invalid email
	@When("user enters invalid mail {string}")
	public void user_enters_invalid_mail(String string) {
		sendkeys(pm.getEmailbtn(), string);
	    
	}
	@When("user enters the valid password {string}")
	public void user_enters_the_valid_password(String string) {
		sendkeys(pm.getPassswordbtn(), string);
	  
	}
	@When("user clicked the login")
	public void user_clicked_the_login() {
		click(pm.getLoginbtn());
	   
	}
	@Then("user should get email validation message")
	public void user_should_get_email_validation_message() {
		String exp="Enter a valid Email address";
		String act = pm.getInvalidemail().getText();
		assertEquals(exp, act);
		System.out.println(act);
	    
	}
	
	//invalid password
	@When("user enters email {string}")
	public void user_enters_email(String string) {
	   sendkeys(pm.getEmailbtn(), string);
	}
	@When("user entered the invalid password {string}")
	public void user_entered_the_invalid_password(String string) {
	   sendkeys(pm.getPassswordbtn(), string);
	}
	@When("user clicked the login  button")
	public void user_clicked_the_login_button() {
		click(pm.getLoginbtn());
	 
	}
	@Then("user should get password validation message")
	public void user_should_get_password_validation_message() {
		String exp="Password must be at least 6 characters long";
		String act = pm.getInvalidpwd().getText();
		assertEquals(exp, act);
		System.out.println(act);
	}
		
	//invalid credentials
		
		
		@When("invalid email entered  {string}")
		public void invalid_email_entered(String string) {
			sendkeys(pm.getEmailbtn(), string);
		   
		}
		@When("invalid password entered {string}")
		public void invalid_password_entered(String string) {
			sendkeys(pm.getPassswordbtn(), string);
		  
		}
		@When("login clicked")
		public void login_clicked() {
			click(pm.getLoginbtn());
		   
		}
		@Then("validation message displayed")
		public void validation_message_displayed() {
		    
		}

	   //empty fields 
		@When("user leaves email empty {string}")
		public void user_leaves_email_empty(String string) throws InterruptedException {
			Thread.sleep(3000);
		   clear(pm.getEmailbtn());
		}
		@When("user leaves password {string} empty")
		public void user_leaves_password_empty(String string) {
		    clear(pm.getPassswordbtn());
		}
		@When("login button is clicked")
		public void login_button_is_clicked() {
			click(pm.getLoginbtn());
		  
		}
		@Then("empty field validation mesage displayed")
		public void empty_field_validation_mesage_displayed() {
			String exp="Email cannot be empty";
			String act = pm.getEmptyemail().getText();
			assertEquals(exp, act);
			System.out.println(act);
		 String exp1="Password cannot be empty";
		 String act1= pm.getEmptypassword().getText();
		 assertEquals(exp1, act1);
		 System.out.println(act1);
		    
		}
	
	//remember me
		@When("user has entered email {string}")
		public void user_has_entered_email(String string) {
			sendkeys(pm.getEmailbtn(), string);
		    
		}
		@When("user has entered password {string}")
		public void user_has_entered_password(String string) {
			sendkeys(pm.getPassswordbtn(), string);
		}

		@When("user clicks the rememberme checkbox")
		public void user_clicks_the_rememberme_checkbox() {
			click(pm.getCheckbox());
		  
		}
		@Then("user has clicked the login")
		public void user_has_clicked_the_login() {
			click(pm.getLoginbtn());
		   
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
