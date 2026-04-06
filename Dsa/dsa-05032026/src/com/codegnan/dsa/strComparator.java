package com.codegnan.dsa;

import java.util.Comparator;

public class strComparator implements Comparator<String> {
	
	@Override
	public int compare(String o1, String o2) {
		if(o1.length()==o2.length()) {
			return o1.charAt(0)-o2.charAt(0);
		}
		return o1.length()-o2.length();
	}

}
