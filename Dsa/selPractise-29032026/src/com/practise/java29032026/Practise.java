package com.practise.java29032026;

import java.util.Arrays;

public class Practise {
	
	
	
	public static void main(String[] args) {
		int []  arr = {1,4,5,6,7,4,3};
		//System.out.println(peak(arr));
		System.out.println(peakMountain(arr, 3));
		
		//System.out.println(Arrays.toString(firstAndLastElement(arr, 0)));
		
		//System.out.println(findFirstAndLast(arr, 9));
	}
	public static int[]  firstAndLastElement(int[] arr,int target) {
		int ans[]= {-1,-1};
		int start = isFirstElement(arr, target, true);
		int end = isFirstElement(arr, target, false);
		ans[0]=start;
		ans[1]=end;
		return ans;
		
	}
	
	public static int isFirstElement(int[] arr,int target,boolean isFirst) {
		int start=0;
		int end= arr.length-1;
		int ans =-1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			if(arr[mid]==target) {
				ans=mid;
				if(isFirst) {
					end=mid-1;
				}else {
					start=mid+1;
				}
			}else if(arr[mid]>target) {
				end=mid-1;
				
			}else {
				start=mid+1;
			}
			
		}
		return ans;
	}
	
	public static int findFirstAndLast(int[] arr,int target) {
		int start=0;
		int end=1;
		
		while(target>arr[end]) {
			int newStart = end+1;
			end = end + (end-start)+1;
			start=newStart;
		}
		return binary(arr, target, start, end);
	}
	public static void findPosition(int[] arr,int[] target) {
		
	}
	
	public static int binary(int[] arr,int target,int start,int end) {
		while(start<=end) {
			int mid = start+(end-start)/2;
			if(arr[mid]==target) {
				return mid;
			}else if(arr[mid]>target) {
				end=mid-1;
				
			}else {
				start=mid+1;
			}
			
		}
		return -1;
	}
	public static int peak(int[] arr) {
		int start=0;
		int end=arr.length-1;
		
		while(start<end) {
			int mid=start+(end-start)/2;
			
			if(arr[mid]>arr[mid+1]) {
				end=mid;
			}else {
				start=mid+1;
			}
		}
		return start;
	}
	
	public static int peakMountain(int[] arr,int target) {
		int peak = peak(arr);
		int firstTry=orderAgnoistic(arr, target, 0, peak);
		if(firstTry!=-1) {
			return firstTry;
		}
		
		return orderAgnoistic(arr, target, peak+1, arr.length-1);
	}
	
	public static int orderAgnoistic(int[] arr,int target,int start,int end) {
		boolean isAscending = arr[start]<arr[end];
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(arr[mid]==target) {
				return mid;
			}
			
			if(isAscending) {
				if(arr[mid]>target) {
					end=mid-1;
				}else {
					start=start+1;
				}
			}else {
				if(arr[mid]<target) {
					end=mid-1;
				}else {
					start=start+1;
				}
			}
		}
		return -1;
	}
}
