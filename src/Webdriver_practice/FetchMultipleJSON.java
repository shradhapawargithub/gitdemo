package Webdriver_practice;

import java.io.IOException;
import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class FetchMultipleJSON {
	
			public static void main(String[] args) throws IOException, ParseException {

			String filePath = "C:\\Users\\ASUS\\Desktop\\Software_testing\\Automation_testing\\JSON_files\\multipleTest.json";

			JSONParser parser = new JSONParser();
			JSONObject jsonObject = (JSONObject) parser.parse(new FileReader(filePath));

			// Get array from key "employees"
			JSONArray usersArray = (JSONArray) jsonObject.get("employees");

			// Loop through all JSON objects
			    for (Object obj :usersArray) {

				JSONObject user = (JSONObject) obj;

				long id = (long) user.get("id");
				String name = (String) user.get("name");
				String role = (String) user.get("role");
				boolean active = (boolean) user.get("active");
				String skills = (String) user.get("skills");

				System.out.println("id     : " + id);
				System.out.println("name : " + name);
				System.out.println("role : " + role);
				System.out.println("active: " + active);
				System.out.println("skills: " + skills);
				
			}
		}

	}

