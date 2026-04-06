package com.codegnan.dsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Dsa27 {
	
	public static void FindFreqHash(int[] arr) {
		Map<Integer,Integer> map = new HashMap();
		int max=0;
		
		
		for(int ch:arr) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
		}
		for(Entry<Integer, Integer> entry:map.entrySet()) {
			System.out.println("value:"+entry.getKey()+"appered"+entry.getValue());
		}
	}
	public static void FindCharFreqHM(String str) {
		char cha[]=str.toCharArray();
		Map<Character,Integer > map = new HashMap();
		
		for(char ch :cha) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		int max=0;
		char maxch ='\0';
		for(Entry<Character, Integer> entry :map.entrySet()) {
			System.out.println("char:"+entry.getKey()+"  appeared  "+entry.getValue());
			
			if(entry.getValue()>max) {
				max=entry.getValue();
				maxch = entry.getKey();
			}else if(entry.getValue()==max) {
				if(entry.getKey()<maxch) {
				max=entry.getValue();
				maxch = entry.getKey();
				}
			}
			
			
		}
		System.out.println(maxch+"maxx value"+max);
		
		
	}
	
	public static void FindFreq(int[] arr) {
		if(arr==null||arr.length==0) {
			return;
		}
		
		boolean[] visited=new boolean[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			if(visited[i]) {
				continue;
			}
			
			int count=1;
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					visited[j]=true;
					count++;
				}
			}
			System.out.println(arr[i]+"--->"+count);
		}
	}
	public static void main(String[] args) {
		int [] arr= {1,2,3,1,2,3,1,2};
		//Dsa27.FindFreq(arr);
		String str = "succcess"; 
		//Dsa27.FindFreqHash(arr);
		Dsa27.FindCharFreqHM(str);
	
	}
}
