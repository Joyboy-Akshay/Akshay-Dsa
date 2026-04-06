package com.codegnan.dsa;

import java.util.Arrays;

public class Dsa24 {
	public void sortByLength(String[] str) {
		for(int i=0;i<str.length;i++) {
			for(int j=0;j<str.length-1;j++) {
				if(str[j+1].length()<str[j].length()) {
					String temp = str[j+1];
					str[j+1]=str[j];
					str[j]=temp;
				
			}
		}
		
	    }
		for(String str1:str) {
			System.out.println(str1);
		}

	}
	
	public void sortByLastDigit(int[] arr) {
		
		for(int i:arr) {
			System.out.println(i);
		}
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr.length-1;j++) {
				int last1 = arr[j]%10;
				int last2=arr[j+1]%10;
				if(last1>last2) {
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
				}else if(last1==last2) {
					if(arr[j]<arr[j+1]) {
						int temp = arr[j+1];
						arr[j+1]=arr[j];
						arr[j]=temp;
						
					}
				}
				
					
			}
		}
		System.out.println(Arrays.toString(arr));
	}
	public void sortEvenFirst(int[] arr) {
		int[] arrr=new int[5];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if((arr[i]%2==0)&&arr[j]%2==0) {
					if(arr[i]<arr[j]) {
						int temp = arr[j];
						arr[j]=arr[i];
						arr[i]=temp;
				}
			}
				
					
				}
			Arrays.sort(arrr, null);
			}
		
		System.out.println(Arrays.toString(arr));
	}
	
	
	public static void main(String[] args) {
		Dsa24 dsa24 = new Dsa24();
		String[] str = {"akshay","hari","shahadath","anujh"}; 
		int[] arr = {-88,-23,-44,-55,-66,-22};
		//dsa24.sortByLength(str);
		//dsa24.sortByLastDigit(arr);
		dsa24.sortEvenFirst(arr);
	}
}
