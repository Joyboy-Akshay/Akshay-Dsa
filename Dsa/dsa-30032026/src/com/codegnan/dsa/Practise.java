package com.codegnan.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Practise {
	public static void main(String[] args) {
		int[] arr= {100,4,101,1,3,2,102,103,104,105};
		System.out.println(findLongestSequence(arr));
		System.out.println(findLongSeq(arr));
	}
	public static int findLongestSequence(int [] arr) {
		
		Arrays.sort(arr);
		int longest=1;
		int count=1;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]==arr[i+1]-1) {
				count++;
			}else if(arr[i]!=arr[i+1]-1) {
				count=1;
			}
			
			
			longest=Math.max(count, longest);
		}
		return longest;
		
	}
	public static int findLongSeq(int[] arr) {
		
		Map<Integer, Boolean> map = new HashMap();
		int longest=0;
		
		for(int num:arr) {
			map.put(num, Boolean.FALSE);
		}
		
		for(int num:arr) {
			int currentLength =1;
			
			int nextNum=num+1;
			
			while(map.containsKey(nextNum)&&map.get(nextNum)==false) {
				currentLength++;
				
				map.put(nextNum, Boolean.TRUE);
				nextNum++;
			}
			
			int prevNum=num-1;
			
			while(map.containsKey(prevNum)&&map.get(prevNum)==false) {
				currentLength++;
				map.put(prevNum, Boolean.TRUE);
				prevNum--;
			}
			
			longest=Math.max(longest, currentLength);
			
		}
		return longest;
				
				
	}
}
