package day24;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class Demo1 {
	public static void main(String[] args) throws IOException {
		FileReader reader=new FileReader("./data/info.csv");
		CSVParser csvpr = CSVParser.parse(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader());
		List<CSVRecord> list = csvpr.getRecords();
		System.out.println(list);
		csvpr.close();
	}

}
