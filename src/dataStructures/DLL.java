package dataStructures;

public class DLL {

	private Node head;
	private Node tail;
	
	private class Node{
		
		private int data;
		private Node next;
		private Node previous;
		
		public Node(int data) {
			this.data = data;
			this.next = null;
			this.previous = null;
		}
	}
	
	public DLL() {
		
		this.head = null;
		this.tail = null;
	}
	
	public void displayForward() {
		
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
	
	public void displayBackward() {
		
		if(tail == null) {
			System.out.println("Nothing to display");
			return;
		}
		
		Node temp = tail;
		while(temp!=null) {
			System.out.print(temp.data + "->");
			temp = temp.previous;
		}
		System.out.println("null");
	}
	
	public void insertFirst(int value) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			tail = node;
			return;
		}
		
		node.next = head;
		head.previous = node;
		head = node;
		
	}
	
	public void insertLast(int value) {
		
		Node node = new Node(value);
		if(tail == null) {
			head = node;
			tail = node;
			return;
		}
		
		tail.next = node;
		node.previous = tail;
		tail = node;
	}
	
	public void insertMid(int value, int position) {
		
		Node node = new Node(value);
		if(head == null) {
			head = node;
			tail = node;
			return;
		}
		
		if(position == 1) {
			node.next = head;
			head.previous = node;
			head = node;
		}else if(position == 5){
			tail.next = node;
			node.previous = tail;
			tail = node;
		}else {
			
			Node temp = head;
			int count = 1;
			while(count < position-1) {
				temp = temp.next;
				count++;
			}
			
			node.previous = temp;
			node.next = temp.next;
			temp.next.previous = node;
			temp.next = node;
		}
	}
	
	public void deleteFirst() {
		
		if(head == null) {
			System.out.println("Nothing to delete");
			return;
		}
		
		if(head == tail) {
			head = null;
			tail = null;
			return;
		}
		
		Node temp = head;
		head = head.next;
		head.previous = null;
		temp.next = null;
	}
	
	public void deleteLast() {
		
		if(tail == null) {
			System.out.println("Nothing to delete");
			return;
		}
		
		if(head == tail) {
			head = null;
			tail = null;
			return;
		}
		
	//	Node temp = tail; 
	    tail = tail.previous; 
	    tail.next = null; 
	//    temp.previous = null; 
	}
	
	public void deleteMid(int position) {
		
		if(head == null) {
			System.out.println("Nothing to delete");
			return;
		}
		
		if(position == 1) {
			
			if(head == tail) {
				head = null;
				tail = null;
				return;
			}
			
			Node temp = head;
			head = head.next;
			head.previous = null;
			temp.next = null;
		}else if(position == 4) {
			if(head == tail) {
				head = null;
				tail = null;
				return;
			}
			
		//	Node temp = tail; 
		    tail = tail.previous; 
		    tail.next = null; 
		//    temp.previous = null; 
		}else if(position > 4) {
			System.out.println("More than length");
			return;
		}
		else {
			Node temp = head;
			int count = 1;
			while(count < position-1) {
				temp = temp.next;
				count++;
			}
			
			Node curr = temp.next;
			temp.next = curr.next;
			curr.next.previous = curr.previous;
			curr.next = null;
			curr.previous = null;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DLL d = new DLL();
		d.insertLast(10);
		d.insertLast(20);
		d.insertLast(30);
		d.insertLast(40);
		d.deleteMid(5);
		d.displayForward();
		d.displayBackward();
		
	}

}
