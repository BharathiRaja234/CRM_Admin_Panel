package Helper_Package;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;

public class Config {
	
	public static Properties prop;

	public Config() throws IOException {
		
	File config = new File("C:\\Users\\HP\\eclipse-workspace\\LocateCrmAdmin\\src\\test\\java\\Dot_Properties\\Data_Property");
	
	FileInputStream file = new FileInputStream(config);
	
	prop = new Properties();
	
	prop.load(file);
	
	}
	
	public String url() {
		String property = prop.getProperty("Url");
		return property;
		
	} 
	
	
}