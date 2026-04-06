package com.codegnan.dsa;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Dsa1606 {
	
	Stack<Integer> inputStack = new Stack<Integer>();
	Stack<Integer> outputStack = new Stack<Integer>();
	
	
	public void push(int i) {
		inputStack.push(i);
	}
	
	public int pop() {
		
		peek();
		return outputStack.pop();
	}
	
	public int peek() {
		
		if(outputStack.isEmpty()) {
			while(!inputStack.isEmpty()) {
				outputStack.push(inputStack.pop());
			}
		}
		return outputStack.peek();
	}
	public boolean isEmpty() {
		
		return inputStack.isEmpty()&&outputStack.isEmpty();
			
	}
	
	
	public static void main(String[] args) {
		
		Dsa1606 object = new Dsa1606();
		object.push(1);
		object.push(2);
		object.push(3);
		object.push(4);
		System.out.println(object.peek());
		System.out.println(object.pop());
		System.out.println(object.peek());
		
		
		
	}
	
	/*public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<>();
		
		queue.add(1);
		queue.offer(2);
		queue.add(3);
		queue.offer(4);
		queue.add(5);
		queue.offer(6);
		
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue.remove());
		System.out.println(queue.peek());
		System.out.println(queue.element());
		System.out.println(queue);
		System.out.println(queue.isEmpty());
		
		
		
	}*/
}
