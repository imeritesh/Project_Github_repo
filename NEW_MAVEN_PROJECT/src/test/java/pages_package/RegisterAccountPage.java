package pages_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterAccountPage {

	WebDriver driver;
	
	public RegisterAccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver , this);}
	
	@FindBy(xpath="gtgrt")
	private WebElement first_name_field;
	
	public void enterFirstName(String first_name) {
		first_name_field.clear();
		first_name_field.sendKeys(first_name);	
	}
	
	@FindBy(xpath="gtgrt")
	private WebElement last_name_field;
	public void enterLastName(String last_name) {
	last_name_field.clear();
	last_name_field.sendKeys(last_name);
	}
	
	
	@FindBy(xpath="gtgrt")
	private WebElement Email_field;
	public void enterEmail(String Email) {
	Email_field.clear();
	Email_field.sendKeys(Email);
	}
	
	
	@FindBy(xpath="gtgrt")
	private WebElement telephone;
	
	
	
	@FindBy(xpath="gtgrt")
	private WebElement password;
	
	
	
	@FindBy(xpath="gtgrt")
	private WebElement password_confirm;
	
	
	
	@FindBy(xpath="gtgrt")
	private WebElement privacy_policy_checkbox;
	
	
	
	@FindBy(xpath="gtgrt")
	private WebElement continue_button;
	
	
	
	@FindBy(xpath="gtgrt")
	private WebElement subscribe_radio_button;
	
	
	
	
	
}
