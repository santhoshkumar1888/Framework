package day24;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class Demo2 {
	public static void main(String[] args) throws IOException {
		FileReader reader=new FileReader("./data/info.csv");
		CSVParser csvpr = CSVParser.parse(reader, CSVFormat.DEFAULT);
		for(  CSVRecord c:csvpr)//for loop -> every row
		{
			String v1 = c.get(0);
			System.out.println(v1+"-");
			String v2 = c.get(1);
			System.out.println(v2+"-");
			String v3 = c.get(0);
			System.out.println(v3+"-");
		}
		csvpr.close();
		
	}

}
