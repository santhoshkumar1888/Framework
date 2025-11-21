package day23;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Demo2 {
	public static void main(String[] args) throws IOException {
		Properties p=new Properties();
		p.load(new FileInputStream("./config.properties"));
		String s = p.getProperty("city");
		System.out.println(s);
		System.out.println(p.getProperty("pin"));
		
	}

}
