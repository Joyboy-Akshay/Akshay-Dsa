package com.codegnan.java;

public class Dsa0104 {
	public static int findMinLengthOfSubArray(String s,String t) {
		int[] map = new int[256];
		
		for(char c:t.toCharArray()) {
			map[c]++;
		}
		
	}
	public static void main(String[] args) {
		String s1="abcdef";
		String s2="a";
		
				findMinLengthOfSubArray(s1, s2);
	}
}
