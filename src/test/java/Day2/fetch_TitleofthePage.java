package Day2;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class fetch_TitleofthePage {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "./softwares/chromedriver.exe");
		
				//System.setProperty("webdriver.gecko.driver", "./softwares/geckodriver.exe");
				
				//System.setProperty("webdriver.edge.driver", "./softwares/msedgedriver.exe");
				
				ChromeDriver driver= new ChromeDriver();
				//FirefoxDriver driver=new FirefoxDriver();
				//EdgeDriver driver=new EdgeDriver();
				
				Thread.sleep(2000);
				driver.manage().window().maximize();
				Thread.sleep(2000);
				driver.get("https://www.orangehrm.com/");
				Thread.sleep(2000);
				
				// to fetch the title
				String title = driver.getTitle();
				System.out.println(title);
				//Human Resources Management Software | OrangeHRM
				
				// to fetch the current url
				String currentUrl = driver.getCurrentUrl();
				System.out.println(currentUrl);
				
				driver.quit();
				
	}

}
