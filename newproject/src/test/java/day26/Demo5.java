package day26;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;

import io.restassured.path.json.JsonPath;

public class Demo5 {

	public static void main(String[] args) throws FileNotFoundException {
		JsonPath json=new JsonPath(new FileInputStream("./data/info.json"));
		LinkedHashMap<String, ArrayList<String>> mp=json.get();
		int countkeys = mp.size();
		System.out.println(countkeys);
		Set<String> allkeys = mp.keySet();
		
		for (String keys : allkeys) {
			System.out.print(keys+":-");
			ArrayList<String> value=mp.get(keys);
		for (int i = 0; i < value.size(); i++) 
		{
			String un=value.get(i);
			System.out.print(un+" ");
		}
		System.out.println();
		
		}
	}

}
