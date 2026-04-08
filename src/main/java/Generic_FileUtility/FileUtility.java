package Generic_FileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	
	public String getDataFromPropertiesFile(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\Win10\\eclipse-workspace\\BackendTestingProject\\Config_Env_Data\\configEnvdata.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String data = pobj.getProperty(key);
		return data;

	}

}
