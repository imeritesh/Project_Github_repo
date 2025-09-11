package test_case_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages_package.HomePage;
import pages_package.RegisterAccountPage;

public class AccountRegistration {
	
	WebDriver driver;
	HomePage homepage;
    RegisterAccountPage register_account_page;
	
	@Test
	public void openTheListOfMyAccountDropdownMenu(){
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
		driver.navigate().to("https://tutorialsninja.com/demo/");
		
		homepage=new HomePage(driver);
		homepage.clickOnMyAccountDropdownMenu();
		homepage.clickOnRegisterOption();}

}
