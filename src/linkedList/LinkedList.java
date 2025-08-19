package linkedList;
public class LinkedList {

	private static Node head;
	
	private static class Node{
		
		private int data;
		private Node next;
		
		public Node(int data) {
			
			this.data = data;
			this.next = null;
		}
		
	}
	
	public void display() {
		
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data + "->");
		    temp = temp.next;
		}
		System.out.println("null");
	}
	
	public int length() {
		
		if(head == null) {
			return 0;
		}
		
		int count = 0;
		Node temp = head;
		while(temp!=null) {
			count++;
			temp = temp.next;
		}
		
		return count;
		
	}
	
	public void insertFirst(int value) {
		
		Node node = new Node(value);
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
	
	/*
	public void insertMid(int value, int position) {
		
		if(position == 1) {
			insertFirst(value);
			return;
		}
		int count = length();
		if(position == count) {
			insertLast(value);
			return;
		}
		Node node = new Node(value);
		Node temp = head;
		for(int i=1;i<position-1;i++) {
			temp= temp.next;
		}
		
		Node current = temp.next;
		node.next = current;
		temp.next = node;
	}
	*/
	
	public void insertMid(int value, int position) {
		
		Node node = new Node(value);
		if(position==1) {
			node.next = head;
			head = node;
		}else {
			Node temp = head;
			int count=1;
			while(count < position-1) {
				temp = temp.next;
				count++;
			}
			Node current = temp.next;
			node.next = current;
			temp.next = node;
		}
		
	}
	
	public Node deleteFirst() {
		
		if(head == null) {
			return null;
		}
		Node temp = head;
		head = head.next;
		temp.next = null;
		return temp;
		
	}
	
	public Node deleteLast() {
		
		if(head == null || head.next == null) {
			return head;
		}
		Node temp = head;
		Node current = null;
		while(temp.next!=null) {
			current = temp;
			temp = temp.next;
		}
		
		current.next = null;
		return temp;
	}
	
	public void deleteMid(int position) {
		
		if(position == 1) {
			head = head.next;
		}else {
			
			Node temp = head;
			int count = 1;
			while(count < position-1) {
				temp = temp.next;
				count++;
			}
			Node current = temp.next;
			temp.next = current.next;
		}
	}
	
	public boolean search(Node head, int value) {
		
		if(head == null) {
			return false;
		}
		Node temp = head;
		while(temp!=null) {
			if(temp.data == value) {
				return true;
			}
			temp = temp.next;
		}
		return false;
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedList l = new LinkedList();
		l.insertFirst(10);
		l.insertFirst(8);
		l.insertFirst(30);
		l.insertFirst(40);
		l.insertFirst(24);
		l.display();
		//System.out.println(l.length());
		l.insertLast(100);
		l.display();
		l.insertMid(80, 1);
		l.display();
		int last = l.length();
		System.out.println(last);
		l.insertMid(91, last+1);
		l.display();
		l.insertMid(200, 4);
		l.display();
		l.deleteFirst();
		l.display();
		l.deleteLast();
		l.display();
		l.deleteMid(6);
		l.display();
		
		if(l.search(head, 80)) {
			System.out.println("found");
		}else {
			System.out.println("not found");
		}
		
	}

}
