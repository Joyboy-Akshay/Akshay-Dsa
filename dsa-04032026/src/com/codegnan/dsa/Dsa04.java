package com.codegnan.dsa;

import java.util.Arrays;

public class Dsa04 {
	String s;
	public String toString() {
		return "+s+";
	}
	public static void isAnagram(String s1,String s2) {
		char[] arr1 = s1.toCharArray();
		char[] arr2 = s2.toCharArray();
		boolean[] bool = new boolean[arr1.length];
		if(arr1.length!=arr2.length) {
			System.out.println("not anagram");
			return;
		}else {
			for(int i=0;i<arr1.length;i++) {
				if(bool[i]) {
					continue;
				}
				
				for(int j=0;j<arr1.length;j++) {
					if(arr1[i]==arr1[j]) {
						bool[j]=true;
						continue;
					}
				
				}
			}
			
		}
		boolean allTrue =true;
		for(boolean b : bool) {
			if(!b) {
				allTrue=false;
			}
		}
		if(allTrue) {
			System.out.println("is a anagram");
		}else {
			System.out.println("not anagram");
		}
	}
	public static boolean isAnagram2(String a,String b) {
		if(a.length()!=b.length()) {
			return false;
		}
		
		int arr[]=new int[26];
		
		for(int i=0;i<a.length();i++) {
			arr[a.charAt(i)-'a']++;
			arr[b.charAt(i)-'a']--;
		}
		for(int count:arr) {
			if(count!=0) {
				return false;
			}
		}
		return true;
	}
	
	public static void isPalindrome(String s) {
		
		int left =0;
		
		String dup1=s.replaceAll("[^a-zA-Z]", "");
		String dup2=dup1.toLowerCase();
		System.out.println(dup2);
		int right =dup2.length()-1;
		while(left<right) {
			if(dup2.charAt(left)==dup2.charAt(right)) {
				left++;
				right--;
			}else {
				System.out.println("not a palindrome");
				return;
			}
			
			
		}
		System.out.println("is a palindrome");
	
		
	}
	public static void  revString(String s) {
		char[] arr = s.toCharArray();
		char[] fake = new char[arr.length];
		int j=0;
		/*for(int i=arr.length-1;i>=0;i--) {
			fake[j]=arr[i];
			j++;
		}
		String orig = new String(fake);
		System.out.println(orig);
		*/
		
	}
	public static void main(String[] args) {
		String s = "A man,a plan,a canal: Panama";
		String a ="hello";
		String b="listens";
		
		/*char [] arr=s.toCharArray();
		int left =0;
		int right =arr.length-1;
		
		while(left<right) {
			if(arr[left]==arr[right]) {
				left++;
				right--;
			}else {
				System.out.println("not a palindrome");
				return;
			}
			
			
		}
		System.out.println("is a palindrome");*/
		revString(a);
		//isAnagram2(a, b);
	}
}
