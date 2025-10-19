package helpersclass;



import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class helpers {
	static WebDriver dri;
	public helpers(WebDriver dri) {
        this.dri = dri;
        PageFactory.initElements(dri, this);
    }
	
	 public String getErrorText() {
		 String errorText = dri.findElement(By.xpath("//h3[@data-test='error']")).getText();
          return errorText;

}
	 
	 public int getProductCount() {
	        List<WebElement> count = dri.findElements(By.xpath("//div[@class='inventory_list']//div[@class='inventory_item']"));

		 return count.size();
		 
		 
	 }
	 
	 public Select Sorting_AtoZ() {
		 WebDriverWait wait = new WebDriverWait(dri, Duration.ofSeconds(10));
	 WebElement dropdown = dri.findElement(By.xpath("//select[@class='product_sort_container']"));
	    Select items = new Select(dropdown);
	    System.out.println(items);
		return items;
	 
}
	 
	 public List<String> productName() {
		    List<WebElement> products = dri.findElements(By.xpath("//div[@class='inventory_item_name']"));
		    List<String> productNames = new ArrayList<>();

		    for (WebElement product : products) {
		     productNames.add(product.getText());
		    }
		    
		    for(String productName:productNames) {
		    	System.out.println(productName);
		    }
		  return productNames;
		}
	  
	 public WebElement AddCart() {
		 WebElement AddCart=dri.findElement(By.xpath("//button[@class='btn_primary btn_inventory']"));
		 return  AddCart;
	 }
	  public WebElement AddCartremove() {
		  WebElement AddCartremove=dri.findElement(By.xpath("//button[@class='btn_primary btn_inventory']"));
			 return  AddCartremove;
	 }
	  
	  public String Title()
	  {
		  String title=dri.getTitle();
		  return title;
		  
		  
	  }

	  public static String getTitle() {
		// TODO Auto-generated method stub
		  String title=dri.getTitle();
		 
		return title;
	  }		   
	  }
	 

