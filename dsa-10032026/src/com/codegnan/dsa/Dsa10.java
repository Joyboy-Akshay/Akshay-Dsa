package com.codegnan.dsa;

import java.util.Arrays;

public class Dsa10 {
	public static void binarySearch(int[] arr,int target) {
		
		int left =0;
		int right=arr.length-1;
		int mid=0;
		while(left<=right) {
			mid=(left+right)/2;
			
			if(arr[mid]==target) {
				System.out.println("found at "+mid);
				return ;
			}else if(arr[mid]>target) {
				right=mid-1;
			}else {
				left=mid+1;
			}
		}
	}
	
	public static void findOrInsert(int[] arr,int target) {
		int left =0;
		int right=arr.length-1;
		int mid=0;
		int last=0;
		int[] arr2 = new int[arr.length+1];
		boolean found=false;
		while(left<=right) {
			mid=(left+right)/2;
			
			if(arr[mid]==target) {
				System.out.println("found at "+mid);
				found=true;
				return ;
			}else if(arr[mid]>target) {
				right=mid-1;
				last=mid;
			}else {
				left=mid+1;
				last=mid;
			}
			for(int i=0;i<arr.length;i++) {
				arr2[i]=arr[i];
			}
			
			if(!found) {
				
					for(int i=arr2.length-1;i>last+1;i--) {
						
						arr2[i]=arr2[i-1];
					}
					arr2[last+1]=target;
							
			}
			System.out.println(Arrays.toString(arr2));
			
		}
		
	
	}
	
	
	public static void main(String[] args) {
		int[] arr= {1,3,5,6};
		//binarySearch(arr, 9);
		findOrInsert(arr, 4);
	}
}
