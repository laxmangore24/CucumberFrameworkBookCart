package steps;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartSteps {

	WebDriver driver;
	
	@Given("Go to Bookcart application")
	public void goToBookcartApplication() {
		
		driver = new ChromeDriver();
		driver.get("https://bookcart.azurewebsites.net/");
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.getTitle();
		
	}

	
	@Given("login in the application with {string} and {string}")
	public void loginInTheApplicationWithAnd(String username, String password) {
		driver.findElement(By.xpath("//span[text()=' Login ']")).click();
		driver.findElement(By.xpath("//input[@formcontrolname='username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@formcontrolname='password']")).sendKeys(password);

		
	}
	@Given("search for a {string}")
	public void searchForA(String bookname) {
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys(bookname);
		try {
			Thread.sleep(2);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("//mat-option[@aria-disabled='false']//span[1]")).click();
		
	}
	@When("add the book to the cart")
	public void addTheBookToTheCart() {
		try {
			Thread.sleep(2);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.xpath("(//button[contains(@class,'mdc-button mdc-button--raised')]//span)[2]")).click();
		
		
	}
	@Then("cart icon should get updated")
	public void cartIconShouldGetUpdated() {
		
		String text = driver.findElement(By.cssSelector("#mat-badge-content-0")).getText();
		Assert.assertEquals(Integer.parseInt(text)>0, true);
		
		driver.quit();
	}


}
