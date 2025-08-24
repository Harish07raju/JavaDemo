package org.Java_DataTable;


import java.util.ArrayList;
import java.util.List;

public class DataTable_1D_Without_Header {
	
	public static void main(String[] args) {
		
//		1D without Header
		List<String> l=new ArrayList<String>(); 
		
		l.add("Raju");
		l.add("raju@gmail.com");
		l.add("polur");
		
		String mail = l.get(0);
		System.out.println(mail);
	}

}
