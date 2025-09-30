package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isDisplayed {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("abcd@1234");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("abcd@1234");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(2000);
		/*
		 * WebElement error_msg = driver.findElement(By.xpath("//span[@for='Email']"));
		 * if(error_msg.isDisplayed()) {
		 * System.out.println("yes error msg is displayed"); }else {
		 * System.out.println("No error msg is not displayed"); }
		 */
		
		
		  boolean displayed =driver.findElement(By.xpath("//span[@for='Email']")).isDisplayed();
		  System.out.println(displayed);
		 
		driver.quit();


	}

}
