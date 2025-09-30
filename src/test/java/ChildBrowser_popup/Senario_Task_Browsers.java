package ChildBrowser_popup;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Senario_Task_Browsers {

	public static void main(String[] args) throws AWTException, InterruptedException {
		
		WebDriver driver= new FirefoxDriver();
		  
		 Robot rbt=new Robot();
		 //by default one window will open and then 3 window should open so total 4 window
		   for (int i = 0; i <3; i++) {
		  rbt.keyPress(KeyEvent.VK_CONTROL);
		  rbt.keyPress(KeyEvent.VK_T);
		  rbt.keyRelease(KeyEvent.VK_CONTROL);
		  rbt.keyRelease(KeyEvent.VK_T);
		  Thread.sleep(1000);
		  }
		  Thread.sleep(2000);
		  Set<String> all_id=driver.getWindowHandles();
		  
		  ArrayList<String> arr=new ArrayList(all_id);
		  
		  String third_tab = arr.get(2);
		  driver.switchTo().window(third_tab);
		  driver.get("https://www.facebook.com");
		  Thread.sleep(1000);
		  
		  String first_tab = arr.get(0);
		  driver.switchTo().window(first_tab);
		  Thread.sleep(1000);
		  driver.get("https://www.youtube.com");
		  Thread.sleep(1000);
		  
		  String SecondTab = arr.get(1);
		  String FourthTab = arr.get(3);
		  
		  driver.switchTo().window(SecondTab);
		  Thread.sleep(2000);
		  driver.close();
		  
		  Thread.sleep(2000);
	
		  driver.switchTo().window(FourthTab);
		  Thread.sleep(2000);
		  driver.close();
		  
		 
	}

}
