package com.codegnan.dsa;

public class DeletionLinkedList {
	public ListNode deleteAtBeginning(ListNode head) {
		if(head==null) {
			return null;
		}
		head= head.next;
		return head;
	}
	
	public ListNode deleteByPosition(ListNode head,int position) {
		
		ListNode deleteNode= new ListNode();
		ListNode ptr = head;
		
		for(int i=1;i<position-1;i++) {
			ptr=ptr.next;
		}
		
		if(ptr==head) {
			head = head.next;
			return head;
		}
		
		
		
		ptr.next=ptr.next.next;
		
		return head;
	}
	
	public ListNode deleteAtEnd(ListNode head) {
		ListNode ptr=head;
		
		while(ptr.next.next!=null) {
			ptr=ptr.next;
		}
		
		ptr.next=null;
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
