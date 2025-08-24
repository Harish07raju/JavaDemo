package org.Java_DataTable;

import java.util.LinkedHashMap;
import java.util.Map;

public class DataTable_1D_WIth_Header {

	public static void main(String[] args) {
		
//		1D With Header
		Map<String, String> m=new LinkedHashMap<String, String>();
		
		m.put("Name", "Raju");
		m.put("Age", "30");
		m.put("Sex", "Male");
		
		String string = m.get("Name");
		System.out.println(string);
		

	}

}
