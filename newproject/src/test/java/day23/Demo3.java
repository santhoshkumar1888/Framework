package day23;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.io.FileOutputStream;

public class Demo3 {
	public static void main(String[] args) throws IOException {
		Properties p=new Properties();
		p.load(new FileInputStream("./config.properties"));
	p.setProperty("Area","LG halli");
	p.store(new FileOutputStream("./config.properties"), "STore update");
		
	}

}
