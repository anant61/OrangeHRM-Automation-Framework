package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
	WebDriver driver;
	public  LoginPage(WebDriver driver) {
		this .driver=driver;
	}
		By username=By.xpath("//input[@name='username']");
		By password=By.name("password");
		By loginButton=By.xpath("//button[@type='submit']");
		By dashboard=By.xpath("//h6[text()='Dashboard']");
		By profileMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");

		By logoutButton = By.xpath("//a[text()='Logout']");
		By errormessage=By.xpath("//p[text()='Invalid credentials']");
		By pimMenu=By.xpath("//span[text()='PIM']");
		By addEmployeeButton =
				By.xpath("//a[text()='Add Employee']");

	    By firstName = By.name("firstName");

		By lastName = By.name("lastName");

		By saveButton =
				By.xpath("//button[@type='submit']");
		
		
		public void enterUsername(String name) {
			driver.findElement(username).sendKeys(name);
		}
		public void enterPassword(String pass) {
			driver.findElement(password).sendKeys(pass);
		}
	  public void submitlogin() {
		  driver.findElement(loginButton).click();
	  }
	  public boolean checkdash() {
		return driver.findElement(dashboard).isDisplayed();  
	  }	
	  public void profilebutton() {
		  driver.findElement(profileMenu).click();
	  }
	  public void logout() {
		  driver.findElement(logoutButton).click();
	  }
	  public boolean checkerror() {

		    WebDriverWait wait =
		            new WebDriverWait(driver, Duration.ofSeconds(10));

		    WebElement error = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(errormessage)
		    );

		    return error.isDisplayed();
		}
   public void clickpim() {
	   driver.findElement(pimMenu).click();
   }
   
  
	public void clickAddEmployee() {

	    driver.findElement(addEmployeeButton).click();
	}

	public void enterFirstName(String fname) {

	    driver.findElement(firstName).sendKeys(fname);
	}

	public void enterLastName(String lname) {

	    driver.findElement(lastName).sendKeys(lname);
	}

	public void clickSave() {

	    driver.findElement(saveButton).click();
	}
}
