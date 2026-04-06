package com.codegnan.dsa;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;


public class Dssa26 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Akshay");
		list.add("bAkshay");
		list.add("dAkshay");
		list.add("cAkshay");
		list.add("rAkshay");
		
		ListIterator<String> iterator1 = list.listIterator() ;
		
		while(iterator1.hasNext()) {
			if(iterator1.next().contains("Akshay")) {
				iterator1.set(null);
			}
		}
			
	}
	
}
