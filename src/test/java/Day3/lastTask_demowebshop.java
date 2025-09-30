package Day3;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class lastTask_demowebshop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("qa.engineer.hemanth@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("123456");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//ul[@class='top-menu']/li[1]/a[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../../div[3]/div[2]/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Fiction']/../../div[3]/div[2]/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Health Book']/../../div[3]/div[2]/input")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[@class='ico-cart'])[1]")).click();
		Thread.sleep(3000);
		//total
		List<WebElement> get_price=driver.findElements(By.xpath("//span[@class='product-subtotal']"));
		Thread.sleep(2000);
		int count = get_price.size();
		
		System.out.println(count);
		double sum=0;
		for(WebElement all_vlaue:get_price)
		{
			String textValue = all_vlaue.getText();
			double x = Double.parseDouble(textValue);
			sum=sum+x;
		}
		
		System.out.println("Total value of all product is :"+sum);
		Thread.sleep(3000);
		
		WebElement sub_total = driver.findElement(By.xpath("(//td[@class='cart-total-right'])[1]/span/span"));
		Thread.sleep(2000);
		String sub_value = sub_total.getText();
		double a = Double.parseDouble(sub_value);
		System.out.println("Sub total value is :"+a);
		if( sum==a)
		{
			System.out.println("compared value is matching "+sum+"=="+a);
		}
		else
		{
			System.out.println("compared value is not matching retry");
		}
		//remove all the selected prodcuts
		
		List<WebElement> remove_all = driver.findElements(By.xpath("//input[@name='removefromcart']"));
		
		for(WebElement  delete:remove_all)
		{
			delete.click();
			Thread.sleep(1000);
		}
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
		Thread.sleep(2000);
	
		driver.quit();
		
	}

}
