package com.codegnan.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Dsa05 {
	
	public static void sort(int[] arr) {
		
		int start = 0;
		int end	 = arr.length-1;
		int mid = 0;
		
		while(mid<=end) {
			if(arr[mid]==0) {
				swap(arr, start, mid);
				start++;
				mid++;
			}else if(arr[mid]==1) {
				mid++;
			}else {
				swap(arr, mid, end);
				end--;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
	public static void swap(int[] arr,int i,int j) {
		int temp = arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}
	
	public static String conIntToStrArr(int[] arr) {
		
		
		
		
		String[] str = new String[arr.length];
		for(int i=0;i<arr.length;i++) {
			str[i]=String.valueOf(i);
		}
		
		Arrays.sort(str,(a,b)->(b+a).compareTo(a+b));
		
		if(str[0].equals("0")) {
			return "0";
		}
		
		
		StringBuilder builder = new StringBuilder();
		for(String s:str) {
			builder.append(s);
		}
		return builder.toString();
		
		
		
	}
	
	public static void sortString(String[] str) {
		List<String> list = Arrays.asList(str);
		
		list.sort((s1,s2)->{
			int diff=s1.length()-s2.length();
			if(diff!=0) {
				return diff;
			}
			return s1.compareTo(s2);
		});
		System.out.println(list);
	}
	
	
	 public static void main(String[] args) {
		 /*ArrayList<String> list = new ArrayList<String>();
			String[] str= {"avacado","pie","kiwi","banana","ananan","apple","pineapple"};
			for(String str2:str) {
				list.add(str2);
			}
			
			Collections.sort(list, new strComparator());
			
			for(String str1:list) {
				System.out.println(str1);
			}*/
		 int[] arr = {1,1,2,0,2,1,0,1};
		 //String[] str= {"avacado","pie","kiwi","banana","ananan","apple","guava","pineapple"};
		 //sortString(str);
		 
		 sort(arr);
	}
}
