package com.codegnan.dsa;

public class Dsa06 {
	public static int maxOfSubArray(int[] arr,int k) {
		int sum=0;
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length-k;i++) {
			sum=0;
			for(int j=i;j<k+i;j++) {
				sum+=arr[j];
				if(sum>=k) {
					min=Math.min(min, j-i+1);
					break;
				}
			}
		}
		return min==Integer.MAX_VALUE?0:min;
	}
	
	public static void slidingWindow(int[] arr,int k) {
		int maxWinSum =0;
		int sum=0;
		
		for(int i=0;i<k;i++) {
			sum+=arr[i];
		}
		maxWinSum=sum;
		
		for(int i=k;i<arr.length;i++) {
			sum=maxWinSum-arr[i-k]+arr[i];
			maxWinSum=Math.min(maxWinSum, sum);
		}
		
		System.out.println(maxWinSum);
	}
	
	
	
	public static void main(String[] args) {
		int[] arr = {2,1,5,1,3,2};
		System.out.println(maxOfSubArray(arr, 3));
		//slidingWindow(arr, 3);
	}
}
