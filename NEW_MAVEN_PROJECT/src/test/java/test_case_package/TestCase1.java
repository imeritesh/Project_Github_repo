package test_case_package;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages_package.HomePage;

public class TestCase1 {

	WebDriver driver;
	HomePage homepage;
	List<WebElement> my_account_dropdown_menu_list;
	
	@Test
	public void openTheListOfMyAccountDropdownMenu() {
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
		driver.navigate().to("https://tutorialsninja.com/demo/");
		
		homepage=new HomePage(driver);
		homepage.clickOnMyAccountDropdownMenu();
		my_account_dropdown_menu_list= homepage.getListOfOptionsInsideMyAccountDropdown();
		System.out.print(my_account_dropdown_menu_list.isEmpty());
		
	}
}
