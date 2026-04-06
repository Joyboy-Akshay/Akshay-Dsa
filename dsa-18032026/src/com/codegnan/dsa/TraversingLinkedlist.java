package com.codegnan.dsa;

public class TraversingLinkedlist {
	public ListNode traverseElements(ListNode head) {
		
		ListNode temp = head;
		while(temp!=null) {
			System.out.print(temp.val+" ");
			temp=temp.next;
		}
		
		return head;
	}
	public static void main(String[] args) {
		
		ListNode l1 = new ListNode(2);
		ListNode l2 = new ListNode(22);
		ListNode l3 = new ListNode(222);
		ListNode l4 = new ListNode(2222);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=null;
		
		ListNode head = l1;
		
		TraversingLinkedlist traversing= new TraversingLinkedlist();
		traversing.traverseElements(head);
				
		
		
	}
}
