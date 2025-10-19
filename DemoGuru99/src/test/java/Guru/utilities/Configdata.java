package Guru.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configdata {
	
	Properties pro;
	public Configdata() throws IOException {
		File file=new File("./configProperties/properties");
		FileInputStream fi=new FileInputStream(file);
		pro=new Properties();
		pro.load(fi);
	}
       
	public String browsername() {
		String browsername=pro.getProperty("browser");
		return browsername;
	}
	
	public String geturl() {
		
		String url=pro.getProperty("url");
		return url;
	}
}

