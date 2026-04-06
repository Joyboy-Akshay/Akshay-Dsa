package com.codegnan.dsa;

import java.util.Arrays;

public class dsa210 {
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
				
			}else {
				left=mid+1;
				
			} 
			for(int i=0;i<arr.length;i++) {
				arr2[i]=arr[i];
			}
			
			if(!found) {
				
					for(int i=arr2.length-1;i>left;i--) {
						
						arr2[i]=arr2[i-1];
					}
					
							
			}
			arr2[left]=target;
			
			
		}
		System.out.println(Arrays.toString(arr2));
		
	
	}
	
	public static int findFirstAndLast(int[] arr,int target) {
		boolean isAscending =true;
		boolean isDescending =true;
		for(int i=0;i<arr.length-1;i++) {
			
			if(arr[i]>arr[i+1]) {
				isAscending=false;
			}
			
			if(arr[i]<arr[i+1]) {
				isDescending=false;
			}
			
			
		}
		System.out.println(isAscending);
		System.out.println(isDescending);
		
		if(isAscending||isDescending) {
			for(int i=0;i<arr.length;i++) {
				
			}
		}else {
			return -1;
		}
		return 0;
		
	}
	
	public static int[] searchRange(int[] nums,int target) {
		int first =findBound(nums,target,true);
		int last=findBound(nums,target,false);
		return new int[] {first,last};
	}
	
	public static int findBound(int[] nums,int target,boolean isFirst) {
		int left=0;
		int right=nums.length-1;
		int index=-1;
		
		while(left<=right) {
			int mid=(left+right)/2;
			if(nums[mid]==target) {
				index=mid;
				if(isFirst) {
					right=mid-1;
				}else {
					left=mid+1;
				}
			}else if(nums[mid]>target) {
				right=mid-1;
			}else {
				left=mid+1;
			}
		}
		return index;
	}
	
	public static void main(String[] args) {
		int[] arr = {5,7,7,8,8,11};
		//findOrInsert(arr, 2);
		findFirstAndLast(arr, 0);
		int target=8;
		int[] result=dsa210.searchRange(arr, target);
		System.out.println(result[0]);
		System.out.println(result[1]);
		
	}
}
