package com.Pom_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_Class {

	WebDriver driver;
	public Pom_Class(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	//login
	//email
	@FindBy(xpath = "//input[@placeholder='Enter email']")
	public WebElement emailbtn;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getEmailbtn() {
		return emailbtn;
	}
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	public void setEmailbtn(WebElement emailbtn) {
		this.emailbtn = emailbtn;
	}
	//password
	@FindBy(xpath = "//input[@type='password']")
	public WebElement passswordbtn;
	public WebElement getPassswordbtn() {
		return passswordbtn;
	}
	public void setPassswordbtn(WebElement passswordbtn) {
		this.passswordbtn = passswordbtn;
	}
	
	//click login
	@FindBy(xpath = "//button[@type='submit']")
	public WebElement loginbtn;
	public WebElement getLoginbtn() {
		return loginbtn;
	}
	public void setLoginbtn(WebElement loginbtn) {
		this.loginbtn = loginbtn;
	}
	//dash board validation
	@FindBy(xpath = "//p[text()='Admin Dashboard']")
	public WebElement dashboard;
	public WebElement getDashboard() {
		return dashboard;
	}
	public void setDashboard(WebElement dashboard) {
		this.dashboard = dashboard;
	}
	
	//invalid email
	@FindBy(xpath="Enter a valid Email address")
	public WebElement invalidemail;
	public WebElement getInvalidemail() {
		return invalidemail;
	}
	public void setInvalidemail(WebElement invalidemail) {
		this.invalidemail = invalidemail;
	}
	
	//invalid password
	@FindBy(xpath = "//p[text()='Password must be at least 6 characters long']")
	public WebElement invalidpwd;
	public WebElement getInvalidpwd() {
		return invalidpwd;
	}
	public void setInvalidpwd(WebElement invalidpwd) {
		this.invalidpwd = invalidpwd;
	}
	//empty fields
	@FindBy(xpath = "//p[text()='Email cannot be empty']")
	public WebElement emptyemail;
	public WebElement getEmptyemail() {
		return emptyemail;
	}
	public void setEmptyemail(WebElement emptyemail) {
		this.emptyemail = emptyemail;
	}
	@FindBy(xpath="//p[text()='Password cannot be empty']")
	public WebElement emptypassword;
	public WebElement getEmptypassword() {
		return emptypassword;
	}
	public void setEmptypassword(WebElement emptypassword) {
		this.emptypassword = emptypassword;
	}
	
	//remember me
	@FindBy(xpath="//input[@type='checkbox']")
	public WebElement checkbox;
	public WebElement getCheckbox() {
		return checkbox;
	}
	public void setCheckbox(WebElement checkbox) {
		this.checkbox = checkbox;
	}
	
	//deals btn
	@FindBy(xpath="(//a[contains(@class,'flex items-center rounded-xl px-4')][5])")
	public WebElement dealsbtn;
	public WebElement getDealsbtn() {
		return dealsbtn;
	}
	public void setDealsbtn(WebElement dealsbtn) {
		this.dealsbtn = dealsbtn;
	}
	//add deal btn
	@FindBy(xpath="//button[text()='Add Deal']")
	public WebElement adddealbtn;
	public WebElement getAdddealbtn() {
		return adddealbtn;
	}
	public void setAdddealbtn(WebElement adddealbtn) {
		this.adddealbtn = adddealbtn;
	}
	
	//add deal
	
	//popup validation
	@FindBy(xpath = "//h2[text()='Add New Deal']")
	public WebElement validationpop;
	public WebElement getValidationpop() {
		return validationpop;
	}
	public void setValidationpop(WebElement validationpop) {
		this.validationpop = validationpop;
	}
	//cancel 
	@FindBy(xpath = "//button[text()='Cancel']")
	public WebElement cancelbtn;
	
	
	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	public void setCancelbtn(WebElement cancelbtn) {
		this.cancelbtn = cancelbtn;
	}
	//customer
	@FindBy(xpath="//select[@name='Customer']")
	public WebElement customer;
	public WebElement getCustomer() {
		return customer;
	}
	public void setCustomer(WebElement customer) {
		this.customer = customer;
	}
	//deal name
	@FindBy(xpath="//input[@placeholder='Enter deal name']")
	public WebElement dealname;
	public WebElement getDealname() {
		return dealname;
	}
	public void setDealname(WebElement dealname) {
		this.dealname = dealname;
	}
	//deal value
	@FindBy(xpath = "//input[@name='dealValue']")
	public WebElement dealvalue;
	public WebElement getDealvalue() {
		return dealvalue;
	}
	public void setDealvalue(WebElement dealvalue) {
		this.dealvalue = dealvalue;
		
	}
	//stage
	@FindBy(xpath = "//select[@name='stage']")
	public WebElement stage;
	
	
	
	public WebElement getStage() {
		return stage;
	}
	public void setStage(WebElement stage) {
		this.stage = stage;
	}
	//probability
	@FindBy(xpath = "//input[@name='Probability']")
	public WebElement probability;
	public WebElement getProbability() {
		return probability;
	}
	public void setProbability(WebElement probability) {
		this.probability = probability;
	}
	
	//notes
	@FindBy(xpath="//input[@name='notes']")
	public WebElement notes;
	public WebElement getNotes() {
		return notes;
	}
	public void setNotes(WebElement notes) {
		this.notes = notes;
	}
	
	//add btn
	@FindBy(xpath = "//button[text()='Add']")
	public WebElement addbtn;
	public WebElement getAddbtn() {
		return addbtn;
	}
	public void setAddbtn(WebElement addbtn) {
		this.addbtn = addbtn;
	}
	
	
	//date
	@FindBy(xpath = "//input[@name='expectedCloseDate']")
	public WebElement closedate;
	
	//deal success validation
	@FindBy(xpath = "//p[text()='Customer Relationship Management']")
	public WebElement dealsuccess;
	
	//login dashboard validate
	@FindBy(xpath = "//p[text()='Admin Dashboard']")
	public WebElement logindashvalidate;
	
	
	//Total pipeline card ui
	@FindBy(xpath = "//h1[text()='Total Pipeline']")
	public WebElement totalpipeline;
	
	//search bar
	@FindBy(xpath = "//input[@placeholder='Search leads....']")
	public WebElement searchbar;
	//search validation
	@FindBy(xpath = "(//h2[text()='Prime Industries'])[1]")
	public WebElement searchvalidate;
	//stage
	@FindBy(xpath = "//option[text()='All Stages']")
    public WebElement stagedrop;	
	//edit btn
	@FindBy(xpath = "(//button[text()='Edit'])[3]")
	public WebElement editbtn;
	//validate edit pop
	@FindBy(xpath = "//h2[text()='Edit Deal']")
	public WebElement editvalidate;
	//update
	@FindBy(xpath = "//button[text()='Update']")
	public WebElement updatebtn;
	
}
