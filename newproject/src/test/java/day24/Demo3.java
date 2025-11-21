package day24;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class Demo3 {
	public static void main(String[] args) throws IOException {
		FileReader reader=new FileReader("./data/info.csv");
		CSVParser csvpr = CSVParser.parse(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader());
		for(  CSVRecord c:csvpr)//for loop -> every row
		{
			String v1 = c.get("id");
			System.out.println(v1+"-");
			String v2 = c.get("name");
			System.out.println(v2+"-");
			String v3 = c.get("work");
			System.out.println(v3+"-");
		}
		csvpr.close();
		
	}

}
