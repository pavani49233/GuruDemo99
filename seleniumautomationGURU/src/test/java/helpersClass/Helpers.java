package helpersClass;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Helpers {
	
WebDriver dri;
    public Helpers(WebDriver dri) {
    	
    	this.dri=dri;
    }
	
	public String gettext(WebDriver dri) {
		String text=dri.findElement(By.xpath("//button[@class='error-button']")).getText();
		return text;
	}
	

}
