package com.codegnan.dsa;

public class ReverseLinkedList {
	public ListNode reverseList(ListNode head) {
		
		
		ListNode preNode=null;
		ListNode currentNode=head;
		
		while(currentNode!=null) {
			ListNode nextNode=currentNode.next;
			currentNode.next= preNode;
			preNode=currentNode;
			currentNode=nextNode;
		}
		head=preNode;
		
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
