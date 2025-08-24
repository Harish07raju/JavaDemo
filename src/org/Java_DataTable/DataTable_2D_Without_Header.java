package org.Java_DataTable;

import java.util.ArrayList;
import java.util.List;

public class DataTable_2D_Without_Header {

	public static void main(String[] args) {
		
//		2D Without Header
		List<ArrayList<String>> l=new ArrayList<ArrayList<String>>(); 
	
//		Inner List
		ArrayList<String> a1=new ArrayList<String>();
		
		a1.add("Janani");
		a1.add("My Wife");
		a1.add("Married on 28th May");
		
		ArrayList<String> a2=new ArrayList<String>();
		
		a2.add("Janu");
		a2.add("Raju Wife");
		a2.add("Polur");
		
		ArrayList<String> a3=new ArrayList<String>();
	
		a3.add("Raju");
		a3.add("Janani Husband");
		a3.add("Love you");
		
//		Outer List
		l.add(a1);
		l.add(a2);
		l.add(a3);
		
		ArrayList<String> arrayList = l.get(1);
		String string2 = arrayList.get(0);
		System.out.println(string2);
		
		String string = l.get(0).get(1);
		System.out.println(string);
		
		
	}
}
