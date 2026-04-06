package com.practise.dsa29032026;

public class ListNode {
	int val;
	ListNode next;
	
	public ListNode(int val) {
		this.val=val;
	}
	
	public static void main(String[] args) {
		ListNode node1= new ListNode(1);
		ListNode node2= new ListNode(2);
		ListNode node3= new ListNode(3);
		ListNode node4= new ListNode(5);
		ListNode head=node1;
		node1.next=node2;
		node2.next=node3;
		node3.next=node4;
		node4.next=null;
		
		InsertionLinkedList list = new InsertionLinkedList();
//		//list.traversing(head);
//		
//		
//		head=list.insertAtBeginning(head, 0);
//		//list.traversing(head);
//		
//		list.insertAtPosition(head, 7, 4);
//		//list.traversing(head);
//		list.insertAtEnd(head, 6);
//		list.traversing(head);
		DeletionLinkedList list2= new DeletionLinkedList();
		//list.traversing(head);
		
		//head=list2.deleteAtBeginning(head);
		//list2.deleteAtPosition(head, 2);
		list2.deleteAtEnd(head);
		list2.traversing(head);
		
		
		
	}
}