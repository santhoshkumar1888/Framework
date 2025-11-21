package day26;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import io.restassured.path.json.JsonPath;

public class Demo3 {

	
	public static void main(String[] args) {
		try {
			JsonPath json=new JsonPath(new FileInputStream("./data/info.json"));
			LinkedHashMap<String, ArrayList<String>> mp = json.get(); //complete JSON object
			ArrayList<String> value =(ArrayList<String>) mp.get("validlogin3");
			String un = value.get(0);
			System.out.println(un);
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		

	}

}
