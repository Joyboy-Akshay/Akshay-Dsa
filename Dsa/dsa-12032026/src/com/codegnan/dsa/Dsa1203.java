package com.codegnan.dsa;

public class Dsa1203 {
	static int result=1 ;
	public static int factorialUsingIteration(int n) {
		int result=1;
		for(int i=1;i<=n;i++) {
			result*=i;
		}
		return result;
	}
	
	public static void factorialUsingRecursion(int n) {
		
		if(n==0) {
			System.out.println(result);
			return ;
		}
		
		 result*=n;
		 n--;
		 factorialUsingRecursion(n);
		 
		 
	}
	
	public static void fibonacci(int n) {
		int a=0;
		int b=1;
		int result=0;
		
		for(int i=2;i<n;i++) {
			int temp = b;
			b+=a;
			a=temp;
		}
		System.out.println(b);
	}
	
	
	
	
	public static int fibonacciUsingRecursion(int n) {
		if(n<=1) {
			return n;
		}
		return fibonacciUsingRecursion(n-1)+fibonacciUsingRecursion(n-2);
	}
	
	
	public static void main(String[] args) {
		//System.out.println(factorialUsingIteration(5));
		
		//factorialUsingRecursion(5);
		//fibonacci(40);
		//System.out.println(sumOfDigitsUsingRecursion(1234));
		System.out.println(reverseString("akshay"));
		
	}
	
	public static int sumOfDigitsUsingRecursion(int n) {
		if(n==0) {
			return 0;
		}
		
		return n%10+sumOfDigitsUsingRecursion(n/10);
	}
	
public static String reverseString(String s) {
		if(s.length()<=1) {
			return s;
		}
		return reverseString((s.substring(1))+s.charAt(0));
	}
}
