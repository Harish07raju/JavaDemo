package org.Java_DataTable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class DataTable_2D_With_Header {

	public static void main(String[] args) {
		
//		2D with Header
		List<LinkedHashMap<String, String>> m=new ArrayList<>() {
		};
		
//		Inner Map
		LinkedHashMap<String, String> l1=new LinkedHashMap<String, String>();
		
		l1.put("Name", "Harish");
		l1.put("Age", "30");
		l1.put("Mail", "harish@gmail.com");
		
       LinkedHashMap<String, String> l2=new LinkedHashMap<String, String>();
		
		l2.put("Name", "Janu");
		l2.put("Age", "27");
		l2.put("Mail", "Janu@gmail.com");
		
       LinkedHashMap<String, String> l3=new LinkedHashMap<String, String>();
		
		l3.put("Name", "RajuJanu");
		l3.put("Age", "31");
		l3.put("Mail", "RajuJanu@gmail.com");
		
//		outer list
		m.add(l1);
		m.add(l2);
		m.add(l3);
		
		LinkedHashMap<String, String> linkedHashMap = m.get(1);
		String string = linkedHashMap.get("Age");
		System.out.println(string);
		
		String string2 = m.get(1).get("Mail");
		System.out.println(string2);
	}
}
