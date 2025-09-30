package Day2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class launch_A_Browser {

	public static void main(String[] args) throws InterruptedException {
		// System.setProperty("webdriver.chrome.driver",
		// "./softwares/chromedriver.exe");

		// System.setProperty("webdriver.gecko.driver", "./softwares/geckodriver.exe");

		//System.setProperty("webdriver.edge.driver", "./softwares/msedgedriver.exe");
//---------------------No Need to Use the Above Statements in Selenium 4 plus versions---------------------
		WebDriver driver= new ChromeDriver(); 
		// WebDriver driver=new FirefoxDriver();
		//WebDriver driver = new EdgeDriver();

		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		//driver.close();
			driver.quit();

	}

}
