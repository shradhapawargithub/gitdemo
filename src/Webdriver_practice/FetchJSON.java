package Webdriver_practice;

import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class FetchJSON {
	
	public static void main(String[] args) throws IOException, ParseException {
		
		String filepath = "C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\JSON_files\\test.json";
	
		JSONParser parser = new JSONParser();
        JSONObject object = (JSONObject) parser.parse(new FileReader(filepath));
         
        //Fetch single value
       String url = (String) object.get("url");
       String username = (String) object.get("username");
       String password = (String) object.get("password");
       String searchItem = (String) object.get("searchItem");
       
       System.out.println("url  :" + url);
       System.out.println("username  :" + username);
       System.out.println("password  :" + password);
       System.out.println("searchItem  :" + searchItem);
       
   	
	}
	
}
