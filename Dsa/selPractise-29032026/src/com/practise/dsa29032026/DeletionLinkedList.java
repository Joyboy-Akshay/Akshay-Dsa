package com.practise.dsa29032026;

public class DeletionLinkedList {
	public ListNode deleteAtBeginning(ListNode head) {
		return head.next;
	}

	public void traversing(ListNode head) {
		ListNode ptr = head;
		
		while(ptr!=null) {
			System.out.print(ptr.val+" ");
			ptr=ptr.next;
		}
	}
	public ListNode deleteAtPosition(ListNode head,int position) {
		ListNode ptr = head;
		
		for(int i=1;i<position-1;i++) {
			ptr=ptr.next;
		}
		ptr.next=ptr.next.next;
		return head;
	}
	public ListNode deleteAtEnd(ListNode head) {
		ListNode ptr = head;
		
		while(ptr.next.next!=null) {
			ptr=ptr.next;
		}
		
		ptr.next=null;
		return head;
	}
}
