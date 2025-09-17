package pages_package;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

	
	Select my_account_dropdown_menu_select_object;
	List<WebElement> list_of_options_inside_my_account_dropdown_menu;
    WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a")
	private WebElement my_account_dropdown_menu;
	public void clickOnMyAccountDropdownMenu() {
		my_account_dropdown_menu.click();}
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
	private WebElement register_option;
	public RegisterAccountPage clickOnRegisterOption() {
		register_option.click();
		return new RegisterAccountPage(driver);}
	
	public List<WebElement> getListOfOptionsInsideMyAccountDropdown() {
		my_account_dropdown_menu_select_object=new Select(my_account_dropdown_menu);
		return list_of_options_inside_my_account_dropdown_menu=my_account_dropdown_menu_select_object.getOptions();}
	
	
	

}
	
