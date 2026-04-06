package com.room.practise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class RoomPractise16 {
	public static void main(String[] args) {
		int[] arr = {10,2,3,20,4,5,10};
		
		for(int i =0;i<arr.length-1;i++) {
			if(arr[i]%10==0)
				arr[i]=arr[i+1];						
		}
		for(int i:arr) {
			System.out.println(i);
		}
    }
}
