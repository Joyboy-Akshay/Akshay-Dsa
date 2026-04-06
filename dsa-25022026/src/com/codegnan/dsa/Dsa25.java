package com.codegnan.dsa;




import java.util.ArrayList;
import java.util.List;

public class Dsa25 {
	
	
	public static void main(String[] args) {
		
		
		
		List<Student> list = new ArrayList<Student>();
		list.add(new Student(10,"akshay"));
		list.add(new Student(20,"skshay"));
		list.add(new Student(30,"vkshay"));
		list.add(new Student(40,"bkshay"));
		
		list.sort((s1,s2)->{
			if(s1.marks!=s2.marks) {
				return s1.marks-s2.marks;
			}else {
				return s1.name.compareTo(s2.name);
				
			}
		});
		
		System.out.println(list.get(0));
		System.out.println(list);
	}
}
