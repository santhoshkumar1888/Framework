package day23;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class Demo4 {

	public static void main(String[] args) throws Exception {
		Properties p=new Properties();
		p.load(new FileInputStream("./config.properties"));
		p.remove("Area");
		p.store(new FileOutputStream("./config.properties"), "removed area");
		

	}

}
