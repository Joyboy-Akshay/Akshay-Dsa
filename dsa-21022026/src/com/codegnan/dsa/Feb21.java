package com.codegnan.dsa;

import java.util.Arrays;

public class Feb21 {
	public int linearSearch(int [] arr,int target) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				System.out.println("Arr["+i+"]");
			}
		}
		return 0;
	}
	public void findName(String[] str, String target) {
		for(int i=0;i<str.length;i++) {
			if(str[i].equals(target)) {
				System.out.println(i);
			}
		}
		
	}
	public void findChar(String str, char target) {
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==target) {
				System.out.println(i);
			}
		}
		
	}
	public void findEven(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
				break;
			}
		}
		
	}
	public void binarySearch(int[] arr,int target) {
		Arrays.sort(arr);
		int low=0;
		int high=arr.length-1;
		System.out.println(Arrays.toString(arr));
		
		
		
		
		while(low<=high) {
			int mid=(low+high)/2;
			if(arr[mid]==target) {
				System.out.println(mid);
				return;
			}else if(target>arr[mid]) {
				low=mid+1;
				
			}else if(target<arr[mid]) {
				high=mid-1;
			}
		}
	}
	
	public static void main(String[] args) {
		Feb21 obj = new Feb21();
		int [] arr= new int[] {1,2,3,4,5,6};
		String str = "anujhaa is a kabaddi player";
		obj.binarySearch(arr, 6);
		//obj.findName(str, "jhaanujh");
		//obj.findChar(str,'k');
	}
}
