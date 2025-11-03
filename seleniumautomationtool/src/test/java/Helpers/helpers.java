package Helpers;

import java.awt.print.PageFormat;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class helpers {
   
	WebDriver dri;
	
	public helpers(WebDriver dri) {
		this.dri=dri;
		PageFactory.initElements(dri, this);
	}
	
	public Alert alertmsg() {
		Alert alert=dri.switchTo().alert();
		return alert;
	}
}
