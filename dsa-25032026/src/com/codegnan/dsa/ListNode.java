package com.codegnan.dsa;

public class ListNode {
	int val;
	ListNode next;
	
	public ListNode(int x) {
		this.val=x;
	}
	
	public ListNode() {
		// TODO Auto-generated constructor stub
	}
	
	public static void main(String[] args) {
		ListNode l1 = new ListNode(3);
		ListNode l2 = new ListNode(5);
		ListNode l3 = new ListNode(7);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=null;
		
		ListNode head = l1;
		DeletionLinkedList deletionLinkedList = new DeletionLinkedList();
		//head=deletionLinkedList.deleteByPosition(head, 1);
		//deletionLinkedList.traversing(head);
		
		//deletionLinkedList.deleteAtEnd(head);
		//deletionLinkedList.traversing(head);
		
		ReverseLinkedList rev = new ReverseLinkedList();
		head=rev.reverseList(head);
		rev.traversing(head);
		
		
		
	}
	

	
}
