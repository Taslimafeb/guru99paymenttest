package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Stepdef {
	WebDriver driver;
	
@Given("Open the browser")
public void open_the_browser() {
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.manage().window().maximize();
    
}

@Given("pass the Guru99 URL {string}")
public void pass_the_guru99_url(String URL) {
  driver.get(URL);
}

@When("select the quantity")
public void select_the_quantity() {
   driver.findElement(By.xpath("//*[@name='quantity']")).click();
   driver.findElement(By.xpath("//*[text()='4']")).click();

}

@When("click buy now")
public void click_buy_now() {
    driver.findElement(By.xpath("//input[@value='Buy Now']")).click();
    
}

@When("add the credit card information")
public void add_the_credit_card_information() {
    driver.findElement(By.xpath("//input[@name='card_nmuber']")).sendKeys("1938194719621978");
    driver.findElement(By.xpath("//*[@id='month']")).click();
	driver.findElement(By.xpath("//*[text()='08']")).click();
	driver.findElement(By.xpath("//*[@id='year']")).click();
	driver.findElement(By.xpath("//*[text()='2026']")).click();
	driver.findElement(By.xpath("//*[@id='cvv_code']")).sendKeys("365");
	driver.findElement(By.xpath("//*[@name='submit']")).click();

}

@Then("Validate payment is Successful")
public void validate_payment_is_successful() {
	boolean payStatus =driver.findElement(By.xpath("//*[text()='Payment successfull!']")).isDisplayed();
	System.out.println("Pay status success = "+payStatus);
	
	
}

@Then("collect the order ID number")
public void collect_the_order_id_number() {
WebElement orderID=driver.findElement(By.xpath("(//*[@class='alt access']//strong)[2]"));
	
	System.out.println("Order id = "+orderID.getText());
}


}
