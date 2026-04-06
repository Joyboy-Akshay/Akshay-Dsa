package com.practise.dsa29032026;

import java.util.List;

public class InsertionLinkedList {
	public ListNode insertAtBeginning(ListNode head,int val) {
		ListNode newNode =new ListNode(val);
		
		newNode.next=head;
		head=newNode;
		return head;
	}
	
	public ListNode insertAtPosition(ListNode head,int value,int position) {
		ListNode newNode= new ListNode(value);
		
		ListNode ptr = head;
		
		for(int i=1;i<position-1;i++) {
			ptr=ptr.next;
		}
		
		
		newNode.next=ptr.next;
		ptr.next=newNode;
		return head;
	}
	public ListNode insertAtEnd(ListNode head,int value) {
		ListNode newNode = new ListNode(value);
		ListNode ptr=head;
		
		while(ptr.next!=null) {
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
}
