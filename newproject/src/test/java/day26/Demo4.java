package day26;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import io.restassured.path.json.JsonPath;

public class Demo4 {

	public static void main(String[] args) throws FileNotFoundException {
		JsonPath json=new JsonPath(new FileInputStream("./data/info.json"));
		LinkedHashMap<String, ArrayList<String>> mp=json.get();
		ArrayList<String> value=mp.get("validlogin1");
		for (int i = 0; i < value.size(); i++) {
			String un=value.get(i);
			System.out.println(un);
		}

	}

}
