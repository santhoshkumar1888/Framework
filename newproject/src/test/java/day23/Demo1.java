package day23;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Demo1 {
	public static void main(String[] args) throws IOException {
		Properties p=new Properties();
		FileInputStream f = new FileInputStream("./config.properties");
		p.load(f);
		String s = p.getProperty("city");
		System.out.println(s);
		System.out.println(p.getProperty("pin"));
		
	}

}
