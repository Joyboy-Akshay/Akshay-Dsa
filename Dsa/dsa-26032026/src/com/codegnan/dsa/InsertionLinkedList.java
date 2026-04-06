package com.codegnan.dsa;

import java.util.List;

public class InsertionLinkedList {
	
	public ListNode insertAtBeginning(ListNode head,int value) {
		ListNode newNode = new ListNode(value);
		
		newNode.next=head;
		head=newNode;
		return head;
	}
	
	public ListNode insertAtPosition(ListNode head,int value,int position) {
		
		ListNode newNode= new ListNode(value);
		ListNode ptr=head;
		for(int i=1;i<position-1;i++) {
			ptr=ptr.next;
		}
		
		newNode.next=ptr.next;
		ptr.next=newNode;
		return head;
		
	}
	
	public ListNode insertAtEnd(ListNode head,int value) {
		ListNode newNode = new ListNode(value);
		ListNode ptr = head;
		while(ptr!=null) {
			ptr=ptr.next;
		}
		
		ptr.next=newNode;
		return head;
	}
	
	public void traversing(ListNode head) {
		ListNode ptr = head;
		while(ptr!=null) {
			System.out.print(ptr.val+" ");
			ptr=ptr.next;
		}
		
	}
	
	public static void main(String[] args) {
		ListNode node1 = new ListNode(4);
		ListNode node2=new ListNode(6);
		ListNode node3=new ListNode(8);
		ListNode head =node1;
		
		node1.next=node2;
		node2.next=node3;
		node3.next=null;
		
		InsertionLinkedList list= new InsertionLinkedList();
		list.traversing(head);
		
		System.out.println();
		
		head=list.insertAtBeginning(head, 2);
		list.traversing(head);
		
		System.out.println();
		
		list.insertAtPosition(head, 5, 3);
		list.traversing(head);
		
	}
}
