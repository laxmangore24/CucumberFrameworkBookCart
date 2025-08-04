package steps;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	WebDriver driver;
	
	@Given("Go to Bookcart application login")
	public void goToBookcartApplicationLogin() {
		
		driver = new ChromeDriver();
		driver.get("https://bookcart.azurewebsites.net/");
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.getTitle();
		
	}

	@Given("click on login")
	public void clickOnLogin() {
		
		driver.findElement(By.xpath("//span[text()=' Login ']")).click();
		
	}

	/*
	 * @Given("Enter username ortoni") public void enterUsernameOrtoni() {
	 * 
	 * driver.findElement(By.xpath("//input[@formcontrolname='username']")).sendKeys
	 * ("ortoni"); }
	 * 
	 * @Given("Enter password pass1234") public void enterPasswordPass1234() {
	 * 
	 * driver.findElement(By.xpath("//input[@formcontrolname='password']")).sendKeys
	 * ("pass1234"); }
	 */
	
	@When("Click on login button")
	public void clickOnLoginButton() {
		
		driver.findElement(By.xpath("//span[text()='Login']")).click();

	}
	@Then("Login shuld be success")
	public void loginShuldBeSuccess() {
		
		String userNameText = driver.findElement(By.xpath("//span[normalize-space(text())='ortoni']")).getText();
		System.out.println(userNameText);
		Assert.assertEquals(userNameText, "ortoni");
		
		driver.close();
		driver.quit();
	}
	
	/*
	 * @Given("Enter username ortonilaxman") public void enterUsernameOrtonilaxman()
	 * {
	 * 
	 * driver.findElement(By.xpath("//input[@formcontrolname='username']")).sendKeys
	 * ("ortonilaxman");
	 * 
	 * }
	 * 
	 * @Given("Enter password passlloo") public void enterPasswordPasslloo() {
	 * 
	 * driver.findElement(By.xpath("//input[@formcontrolname='password']")).sendKeys
	 * ("passlloo");
	 * 
	 * }
	 */
	@When("Login shuld Fail")
	public void loginShuldFail() {
	    driver.quit();
	}
	
	@Given("Enter username as {string}")
	public void enterUsernameAs(String username) {
		
	    driver.findElement(By.xpath("//input[@formcontrolname='username']")).sendKeys(username);
	}
	@Given("Enter password as {string}")
	public void enterPasswordAs(String password) {
		
		driver.findElement(By.xpath("//input[@formcontrolname='password']")).sendKeys(password);
	}


}
