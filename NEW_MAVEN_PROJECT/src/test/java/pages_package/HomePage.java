package pages_package;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a")
	private WebElement my_account_dropdown_menu;
	private List<WebElement> list_of_options_inside_my_account_dropdown_menu;
	public void clickOnMyAccountDropdownMenu() {
		my_account_dropdown_menu.click();}
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
	private WebElement register_option;
	public RegisterAccountPage clickOnRegisterOption() {
		register_option.click();
		return new RegisterAccountPage(driver);}
	
	public void ListOfOptionsInsideMyAccountDropdown() {
	list_of_options_inside_my_account_dropdown_menu.toString();}
	
	
	

}
	
