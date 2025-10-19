package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigData {

	
Properties pro;
	

	public ReadConfigData() throws IOException {
		File file=new File("./Configuration/config.properties");
		FileInputStream fi=new FileInputStream(file);
		pro=new Properties();
		pro.load(fi);
	}
	
	
	public String getBrowserName() {
		String BrowserName= pro.getProperty("Browser");
		return BrowserName;
	}
	
	public String getUrl() {
		String Url=pro.getProperty("Url");
		return Url;
	}
}
