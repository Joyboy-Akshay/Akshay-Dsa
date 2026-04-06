package com.codegnan.practise;

import java.util.Scanner;

public class Practise06 {
	public void fibbonacci(int n) {
		Scanner sc = new Scanner(System.in);
		
		n=sc.nextInt();
		
		int a =0;
		int b=1;
		int count=2;
		
		while(count<=n) {
			int temp=b;
			b=b+a;
			a=temp;
			count++;
		}
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		Practise06 practise06 = new Practise06();
		System.out.println();
				
	}
}
