package dataStructures;

public class SLL {

	private Node head;
	
	private class Node{
		
		private int data;
		private Node next;
		
		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	public void display() {
		
		if(head == null) {
			System.out.println("Nothing to display");
			return;
		}
		
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data + "->");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	public void insertFirst(int value) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			return;
		}
		
		node.next = head;
		head = node;
	}
	
	public void insertLast(int value) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			return;
		}
		
		Node temp = head;
		while(temp.next!=null) {
			temp = temp.next;
		}
		
		temp.next = node;
		
	}
	
	public void insertMid(int value, int position) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			return;
		}
		
		if(position == 1) {
			node.next = head;
			head = node;
		}else {
			int count = 1;
			Node temp = head;
			while(count < position -1) {
				temp = temp.next;
				count++;
			}
			
			Node next = temp.next;
			temp.next = node;
			node.next = next;
		}
	}
	
	public Node deleteFirst() {
		
		if(head == null) {
			System.out.println("Nothing to delete");
			return head;
		}
		
		Node temp = head;
		head = temp.next;
		temp.next = null;
		return temp;
	}
	
	public Node deleteLast() {
		
		if(head == null) {
			System.out.println("Nothing to delete");
			return head;
		}
		
		if(head.next == null) {
			head = null;
			return head;
		}
		
		Node temp = head;
		Node curr = null;
		
		while(temp.next!=null) {
			curr = temp;
			temp = temp.next;
		}
		curr.next = null;
		return temp;
	}
	
	public void deleteMid(int position) {
		
		if(head == null) {
			System.out.println("nothing to delete");
			return;
		}
		
		if(position == 1) {
			head = head.next;
		}else {
			int count = 1;
			Node temp = head;
			while(count < position-1) {
				temp = temp.next;
				count++;
			}
			
			Node next = temp.next;
			temp.next = next.next;
			
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SLL s = new SLL();
		s.insertLast(1);
		s.insertLast(1);
		s.insertLast(2);
		s.insertLast(3);
		s.insertLast(3);
		
		
		s.display();
		
		
		
	}

}
