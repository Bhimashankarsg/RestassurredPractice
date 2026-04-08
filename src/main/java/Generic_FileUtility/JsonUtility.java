package Generic_FileUtility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws Throwable {
		FileReader filer = new FileReader("./BlazeCommonData/CommonData.json");
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(filer);
		JSONObject map = (JSONObject) obj;
		String data =  (String) map.get(key);
		return data;
	}

}
