package StepDefinition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileReader;
import java.io.IOException;

import org.junit.Assert;
import org.openqa.selenium.WebElement;

import com.Base_Class.Base_Class;
import com.Pom_Class.Pom_Class;

import Helper_Package.File_reader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.bytebuddy.matcher.ClassLoaderParentMatcher;

public class CrmStepDefinition extends Base_Class {
	
	Pom_Class pm=new Pom_Class(driver);
	
	//login
	
	@Given("user launched the application")
	public void user_launched_the_application() throws IOException {
		String url = File_reader.getInstance().getInstanceAR().url();
		driver.get(url);
		maximize();
		implicitwait();
	}
	@When("user enters the email in {string}")
	public void user_enters_the_email_in(String string) {
		sendkeys(pm.getEmailbtn(), string);
	}
	@When("user enters the password in {string}")
	public void user_enters_the_password_in(String string) {
		sendkeys(pm.getPassswordbtn(), string);
		
	}
	@When("user clicks login")
	public void user_clicks_login() {
		click(pm.getLoginbtn());
	}
	@Then("user should be navigated to dashboard {string}")
	public void user_should_be_navigated_to_dashboard(String string) {
	    if (isElementDisplayed(pm.logindashvalidate)) {
	    	System.out.println("login success");
	    }
		else {
			System.out.println("login failed");
		}	
		}
	

	//deals
	@When("user clicks deals on the dashboard")
	public void user_clicks_deals_on_the_dashboard() {
		jsClick(pm.getDealsbtn());
//		waitforClick(pm.getDealsbtn());
//		click(pm.getDealsbtn());
		
		
		
	}

  @When("user validates total pipeline card")
  public void user_validates_total_pipeline_card() {
	  String exp="Total Pipeline";
	  String act = pm.totalpipeline.getText();
	  assertEquals(exp, act);
	  System.out.println(act);
  
	
  }


	@When("user clicks add deal button")
	public void user_clicks_add_deal_button() {
		jsClick(pm.getAdddealbtn());
		//waitforClick(pm.getAdddealbtn());
	   // click(pm.getAdddealbtn());
	}

	
	//add deal
	@Then("user should see add new deal page")
	public void user_should_see_add_new_deal_page() {
		if (isElementDisplayed(pm.getValidationpop())) {
			System.out.println("popup is displayed");
			
		}else {
			System.out.println("poup not displayed");
		}
	    
	}
	@Then("user clicks cancel button")
	public void user_clicks_cancel_button() {
		click(pm.getCancelbtn());
	    
	}
	@When("user clicked add deal button")
	public void user_clicked_add_deal_button() {
	    jsClick(pm.getAdddealbtn());
	}
	@Then("user selects customer category")
	public void user_selects_customer_category() {
		
		click(pm.getCustomer());
		selecyByVisibletext(pm.getCustomer(), "Prime Industries");
		click(pm.getCustomer());
		
	    
	}
	@Then("user enters {string} in deal name")
	public void user_enters_in_deal_name(String string) {
		sendkeys(pm.getDealname(), string);
	   
	}
	@Then("user enters {string} in deal value")
	public void user_enters_in_deal_value(String string) {
	   sendkeys(pm.getDealvalue(), string);
	}
	@Then("user selected stage")
	public void user_selected_stage() {
		click(pm.getStage());
		selectByValue(pm.getStage(), "New");
		click(pm.getStage());
	  
	}

	 @Then("user enters the {string} in probaility")
	 public void user_enters_the_in_probaility(String string) {
		 sendkeys(pm.getProbability(), string);
	     
	    }
	 @Then("user gives {string}")
	 public void user_gives(String string) {
	     clear(pm.closedate);
	     sendkeys(pm.closedate, string);
	 }
	@Then("user enters the {string} in notes")
	public void user_enters_the_in_notes(String string) {
	    sendkeys(pm.getNotes(), string);
	}
	@Then("user clicks add button")
	public void user_clicks_add_button() {
		click(pm.getAddbtn());
	  
	}
	@Then("deal shoul be saved and redirected to dashboard")
	public void deal_shoul_be_saved_and_redirected_to_dashboard() {
	    if (isElementDisplayed(pm.dealsuccess)) {
	    	System.out.println("deal success");
			
		}else {
			System.out.println("deal not success");
		}
	}
	
	//search bar
	@When("user enters deal name in {string} and search the business")
	public void user_enters_deal_name_in_and_search_the_business(String string) {
		//waitforClick(pm.searchbar);
		jsClick(pm.searchbar);
		sendkeys(pm.searchbar, string);
	
	}
	@Then("relevant details should be displayed")
	public void relevant_details_should_be_displayed() {
		String exp="Prime Industries";
		String act = pm.searchvalidate.getText();
		assertEquals(exp, act);
		System.out.println(act);
	
	}
	//edit 
	@When("user clicks the edit button")
	public void user_clicks_the_edit_button() {
		jsClick(pm.editbtn);
		//click(pm.editbtn);
	   
	}
	@Then("edit page should be displayed")
	public void edit_page_should_be_displayed() {
		String exp="Edit Deal";
		String act = pm.editvalidate.getText();
		assertEquals(exp, act);
		System.out.println(act);
		
		
	}
	@Then("user enters {string} in deal name field")
	public void user_enters_in_deal_name_field(String string) {
		clear(pm.dealname);
		sendkeys(pm.dealname, string);
	
	}
	@Then("user entered {string} in deal value field")
	public void user_entered_in_deal_value_field(String string) {
		clear(pm.dealvalue);
		sendkeys(pm.dealvalue, string);
	   
	}
	@When("user clicked the add")
	public void user_clicked_the_add() {
		click(pm.updatebtn);
	   
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
