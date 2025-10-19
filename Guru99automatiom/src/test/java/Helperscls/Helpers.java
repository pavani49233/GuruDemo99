package Helperscls;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Helpers {
	
WebDriver dri;
	
	public String title(WebDriver dri) {
		String currtitle=dri.getTitle();
		return currtitle;
	}
	
	public void scroll(WebDriver dri){
	    JavascriptExecutor js=(JavascriptExecutor)dri;
	    js.executeScript("window.scrollBy,(0,300)");
	}
	public Alert alert(WebDriver dri) {
		Alert actual=dri.switchTo().alert();
		return actual;
		
	}

}
