package com.codegnan.dsa;

import java.util.Arrays;
import java.util.Comparator;

public class Student  {
	String name;
	int marks;
	public Student(int marks,String name) {
		this.marks=marks;
		this.name=name;
	}
	public Student() {
		
	}
	
	@Override
	public String toString() {
		return name+" "+marks;
	}
	
}
