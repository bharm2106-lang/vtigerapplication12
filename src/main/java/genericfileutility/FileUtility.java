package genericfileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String getdataFromPropertyFile(String filePath,String key) throws IOException
	{
	FileInputStream fis = new FileInputStream(filePath);
	Properties pobj = new Properties();
	pobj.load(fis);
	String value= pobj.getProperty(key);
	return value;
	}

}
