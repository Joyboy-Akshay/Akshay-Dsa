package com.room.practise;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class RoomPractise15 {
	public static void evenDigits(int[] arr) {
		int count=0;
		
		 for(int i=0;i<arr.length;i++) {
			 int count2=0;
			 int temp = arr[i];
			 while(temp>0) {
				 temp=temp/10;
				 
				 count2++;
				 
				 
			 }
			 if(count2%2==0) {
				 count++;
			 }
		 }if(count>0) {
			 System.out.print(count);
		}else {
			System.out.println("no numbers");
		}
	}
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       /* int[] arr= new int[5];
       // for(int i=0;i<arr.length;i++){
         //   arr[i]=sc.nextInt();
        //}
        for (Object elem : arr) {
            System.out.println(elem);
            
        }
        int[][] arrr={
                {1,2,3},
                {1,2,3},
                {1,2,3}
            };
            System.out.println(arrr[0][1]);*/
        
        /*ArrayList<ArrayList<Integer> > list = new ArrayList<ArrayList<Integer>>();
        
        for(int i=0;i<3;i++) {
        	list.add(new ArrayList<>());
        }
        
        for(int i=0;i<3;i++) {
        	for(int j=0;j<3;j++) {
        		list.get(i).add(sc.nextInt());
        	}
        }
        
        System.out.println(list);*/
        int[] arr= {1,111,111,};
        
        evenDigits(arr);
    }
}
