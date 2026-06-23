package Helper_Package;

import java.io.IOException;

public class File_reader {
	
	public File_reader() {
	}
	
	
	public static File_reader getInstance() {
		
		File_reader reader = new File_reader();
		return reader;
		
	} 
	
	public static Config  getInstanceAR() throws IOException {
		Config co= new Config();
		return co;
		
		
	}
	
	


}
