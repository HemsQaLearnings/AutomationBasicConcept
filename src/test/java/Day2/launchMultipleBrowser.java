package Day2;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class launchMultipleBrowser {

	public static WebDriver driver;
	
	public static void firefoxLaunch() throws InterruptedException {
	// TODO Auto-generated method stub
		//WebDriver driver=new FirefoxDriver();
	driver=new FirefoxDriver();
	driver.get("https://www.facebook.com/");
	Thread.sleep(3000);
	driver.quit();
	}
	public static void ChromeLaunch() throws InterruptedException {
	// TODO Auto-generated method stub
	driver=new ChromeDriver();
	driver.get("https://www.myntra.com/");
	Thread.sleep(3000);
	driver.quit();
	}
	
	public static void EdgeLaunch() throws InterruptedException {
	// TODO Auto-generated method stub
	driver=new EdgeDriver();
	driver.get("https://www.redbus.com/");
	Thread.sleep(3000);
	driver.quit();
	}

	public static void main(String[] args) throws Throwable 
	{
		firefoxLaunch();
		ChromeLaunch();
		EdgeLaunch();
	}

}
