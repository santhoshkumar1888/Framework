package day25;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

import io.restassured.path.json.JsonPath;

public class Demo4 {

	public static void main(String[] args) {
		try {
			JsonPath json=new JsonPath(new FileInputStream("./data/mycity.json"));
			List<Map<String, String>> travel = json.getList("travel");
			Map<String, String> area = travel.get(0);
			String value = area.get("road");
			System.out.println(value);
			Map<String, String> area1 = travel.get(1);
			String value1 = area1.get("train");
			System.out.println(value1);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}

}
